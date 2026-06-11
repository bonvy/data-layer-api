package it.francesco.bonvecchio.market.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveExchangesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMarketHolidayDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMarketStatusResponseDto;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class MarketMassiveMapperTest {

    private final MarketMassiveMapper mapper = new MarketMassiveMapperImpl();

    @Test
    void to_exchanges_maps_all_fields() {
        var exchangeDto = new MassiveExchangesResponseDto.ExchangeDto(
                1L, "XNAS", "Nasdaq", "XNAS", "XNAS", "T", "stocks", "us", "exchange", "https://www.nasdaq.com");

        var exchanges = mapper.toExchanges(List.of(exchangeDto));

        assertThat(exchanges).hasSize(1);
        var exchange = exchanges.getFirst();
        assertThat(exchange.id()).isEqualTo(1L);
        assertThat(exchange.acronym()).isEqualTo("XNAS");
        assertThat(exchange.name()).isEqualTo("Nasdaq");
        assertThat(exchange.mic()).isEqualTo("XNAS");
        assertThat(exchange.operatingMic()).isEqualTo("XNAS");
        assertThat(exchange.participantId()).isEqualTo("T");
        assertThat(exchange.assetClass()).isEqualTo("stocks");
        assertThat(exchange.locale()).isEqualTo("us");
        assertThat(exchange.type()).isEqualTo("exchange");
        assertThat(exchange.url()).isEqualTo("https://www.nasdaq.com");
    }

    @Test
    void to_market_status_maps_nested_records() {
        var dto = new MassiveMarketStatusResponseDto(false, true, "extended-hours", "2026-01-02T08:00:00-05:00",
                new MassiveMarketStatusResponseDto.CurrenciesDto("open", "closed"),
                new MassiveMarketStatusResponseDto.ExchangesDto("extended-hours", "extended-hours", "closed"),
                Map.of("s_and_p", "closed"));

        var marketStatus = mapper.toMarketStatus(dto);

        assertThat(marketStatus.afterHours()).isFalse();
        assertThat(marketStatus.earlyHours()).isTrue();
        assertThat(marketStatus.market()).isEqualTo("extended-hours");
        assertThat(marketStatus.serverTime()).isEqualTo("2026-01-02T08:00:00-05:00");
        assertThat(marketStatus.currencies().crypto()).isEqualTo("open");
        assertThat(marketStatus.currencies().fx()).isEqualTo("closed");
        assertThat(marketStatus.exchanges().nasdaq()).isEqualTo("extended-hours");
        assertThat(marketStatus.exchanges().nyse()).isEqualTo("extended-hours");
        assertThat(marketStatus.exchanges().otc()).isEqualTo("closed");
        assertThat(marketStatus.indicesGroups()).containsEntry("s_and_p", "closed");
    }

    @Test
    void to_market_holidays_maps_dates_and_instants() {
        var holidayDto = new MassiveMarketHolidayDto("2026-07-03", "NYSE", "Independence Day", "early-close",
                "2026-07-03T13:30:00.000Z", "2026-07-03T17:00:00.000Z");

        var holidays = mapper.toMarketHolidays(List.of(holidayDto));

        assertThat(holidays).hasSize(1);
        var holiday = holidays.getFirst();
        assertThat(holiday.date()).isEqualTo(LocalDate.of(2026, 7, 3));
        assertThat(holiday.exchange()).isEqualTo("NYSE");
        assertThat(holiday.name()).isEqualTo("Independence Day");
        assertThat(holiday.status()).isEqualTo("early-close");
        assertThat(holiday.open()).isEqualTo(Instant.parse("2026-07-03T13:30:00.000Z"));
        assertThat(holiday.close()).isEqualTo(Instant.parse("2026-07-03T17:00:00.000Z"));
    }

    @Test
    void to_market_holidays_handles_null_open_and_close() {
        var holidayDto = new MassiveMarketHolidayDto("2026-12-25", "NYSE", "Christmas", "closed", null, null);

        var holidays = mapper.toMarketHolidays(List.of(holidayDto));

        assertThat(holidays.getFirst().open()).isNull();
        assertThat(holidays.getFirst().close()).isNull();
    }

    @Test
    void map_local_date_parses_iso_date_and_handles_null() {
        assertThat(mapper.mapLocalDate("2026-07-03")).isEqualTo(LocalDate.of(2026, 7, 3));
        assertThat(mapper.mapLocalDate(null)).isNull();
    }
}
