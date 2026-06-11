package it.francesco.bonvecchio.indicators.infrastructure.massive;

import it.francesco.bonvecchio.indicators.domain.model.RetrieveIndicators;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveMacdIndicators;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveIndicatorsResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMacdResponseDto;
import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.SeriesType;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class IndicatorsMassiveMapperTest {

    private final IndicatorsMassiveMapper mapper = new IndicatorsMassiveMapperImpl();

    @Test
    void to_domain_maps_aggregates_and_values() {
        var aggregate = new MassiveIndicatorsResponseDto.Aggregate(
                "AAPL", new BigDecimal("1000"), new BigDecimal("150.5"), new BigDecimal("149"),
                new BigDecimal("151"), new BigDecimal("152"), new BigDecimal("148"), 1_700_000_000_000L, 500L);
        var value = new MassiveIndicatorsResponseDto.IndicatorValue(1_700_000_000_000L, new BigDecimal("150.25"));
        var dto = new MassiveIndicatorsResponseDto(
                new MassiveIndicatorsResponseDto.Results(
                        new MassiveIndicatorsResponseDto.UnderlyingData(List.of(aggregate), "url"),
                        List.of(value)),
                "OK", "req-1", null);

        var report = mapper.toDomain(dto);

        assertThat(report.aggregates()).hasSize(1);
        var stockAggregate = report.aggregates().getFirst();
        assertThat(stockAggregate.ticker()).isEqualTo("AAPL");
        assertThat(stockAggregate.open()).isEqualByComparingTo("149");
        assertThat(stockAggregate.close()).isEqualByComparingTo("151");
        assertThat(stockAggregate.timestamp()).isEqualTo(Instant.ofEpochMilli(1_700_000_000_000L));
        assertThat(stockAggregate.transactions()).isEqualTo(500L);

        assertThat(report.values()).hasSize(1);
        var indicatorValue = report.values().getFirst();
        assertThat(indicatorValue.value()).isEqualByComparingTo("150.25");
        assertThat(indicatorValue.timestamp()).isEqualTo(Instant.ofEpochMilli(1_700_000_000_000L));
    }

    @Test
    void to_massive_ticker_indicator_request_param_dto_maps_all_fields() {
        var retrieveIndicators = new RetrieveIndicators(
                "AAPL", TimeSpan.DAY, true, 50, SeriesType.CLOSE, false, Order.DESC, 10);

        var dto = mapper.toMassiveTickerIndicatorRequestParamDto(retrieveIndicators);

        assertThat(dto.getTimeSpan()).isEqualTo(TimeSpan.DAY);
        assertThat(dto.isAdjusted()).isTrue();
        assertThat(dto.getWindow()).isEqualTo(50);
        assertThat(dto.getSeriesType()).isEqualTo(SeriesType.CLOSE);
        assertThat(dto.isExpandUnderlying()).isFalse();
        assertThat(dto.getOrder()).isEqualTo(Order.DESC);
        assertThat(dto.getLimit()).isEqualTo(10);
    }

    @Test
    void to_macd_data_report_maps_macd_values() {
        var macdValue = new MassiveMacdResponseDto.MacdValue(
                1_700_000_000_000L, new BigDecimal("2.5"), new BigDecimal("1.8"), new BigDecimal("0.7"));
        var dto = new MassiveMacdResponseDto(
                new MassiveMacdResponseDto.Results(
                        new MassiveIndicatorsResponseDto.UnderlyingData(List.of(), "url"),
                        List.of(macdValue)),
                "OK", "req-1", null);

        var report = mapper.toMacdDataReport(dto);

        assertThat(report.values()).hasSize(1);
        var value = report.values().getFirst();
        assertThat(value.value()).isEqualByComparingTo("2.5");
        assertThat(value.signal()).isEqualByComparingTo("1.8");
        assertThat(value.histogram()).isEqualByComparingTo("0.7");
        assertThat(value.timestamp()).isEqualTo(Instant.ofEpochMilli(1_700_000_000_000L));
    }

    @Test
    void to_massive_ticker_macd_request_param_dto_maps_all_fields() {
        var retrieveMacdIndicators = new RetrieveMacdIndicators(
                "AAPL", TimeSpan.DAY, true, 12, 26, 9, SeriesType.CLOSE, false, Order.DESC, 10);

        var dto = mapper.toMassiveTickerMacdRequestParamDto(retrieveMacdIndicators);

        assertThat(dto.getTimeSpan()).isEqualTo(TimeSpan.DAY);
        assertThat(dto.isAdjusted()).isTrue();
        assertThat(dto.getShortWindow()).isEqualTo(12);
        assertThat(dto.getLongWindow()).isEqualTo(26);
        assertThat(dto.getSignalWindow()).isEqualTo(9);
        assertThat(dto.getSeriesType()).isEqualTo(SeriesType.CLOSE);
        assertThat(dto.isExpandUnderlying()).isFalse();
        assertThat(dto.getOrder()).isEqualTo(Order.DESC);
        assertThat(dto.getLimit()).isEqualTo(10);
    }

    @Test
    void map_long_to_instant_converts_epoch_millis() {
        assertThat(mapper.mapLongToInstant(0L)).isEqualTo(Instant.EPOCH);
        assertThat(mapper.mapLongToInstant(1_700_000_000_000L)).isEqualTo(Instant.ofEpochMilli(1_700_000_000_000L));
    }
}
