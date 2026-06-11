package it.francesco.bonvecchio.market.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveExchangesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMarketHolidayDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMarketStatusResponseDto;
import it.francesco.bonvecchio.market.domain.model.FetchExchangesResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketHolidaysResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketStatusResult;
import it.francesco.bonvecchio.market.domain.model.RetrieveExchanges;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FetchMarketMassiveAdapterTest {

    @Mock
    MassiveApiClient massiveApiClient;

    FetchMarketMassiveAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new FetchMarketMassiveAdapter(massiveApiClient, new MarketMassiveMapperImpl());
    }

    @Test
    void fetch_exchanges_returns_success_on_valid_response() {
        var exchangeDto = new MassiveExchangesResponseDto.ExchangeDto(
                1L, "XNAS", "Nasdaq", "XNAS", "XNAS", "T", "stocks", "us", "exchange", "https://www.nasdaq.com");
        var response = new MassiveExchangesResponseDto(1, "req-1", List.of(exchangeDto), "OK");
        when(massiveApiClient.fetchExchanges("stocks", "us")).thenReturn(response);

        var result = adapter.fetchExchanges(new RetrieveExchanges("stocks", "us"));

        assertThat(result).isInstanceOf(FetchExchangesResult.Success.class);
        var success = (FetchExchangesResult.Success) result;
        assertThat(success.exchanges()).hasSize(1);
        assertThat(success.exchanges().getFirst().name()).isEqualTo("Nasdaq");
        verify(massiveApiClient).fetchExchanges("stocks", "us");
    }

    @Test
    void fetch_market_status_returns_success_on_valid_response() {
        var response = new MassiveMarketStatusResponseDto(false, true, "extended-hours", "2026-01-02T08:00:00-05:00",
                new MassiveMarketStatusResponseDto.CurrenciesDto("open", "open"),
                new MassiveMarketStatusResponseDto.ExchangesDto("extended-hours", "extended-hours", "closed"),
                Map.of("s_and_p", "closed"));
        when(massiveApiClient.fetchMarketStatus()).thenReturn(response);

        var result = adapter.fetchMarketStatus();

        assertThat(result).isInstanceOf(FetchMarketStatusResult.Success.class);
        var success = (FetchMarketStatusResult.Success) result;
        assertThat(success.marketStatus().market()).isEqualTo("extended-hours");
        assertThat(success.marketStatus().exchanges().nyse()).isEqualTo("extended-hours");
        verify(massiveApiClient).fetchMarketStatus();
    }

    @Test
    void fetch_market_holidays_returns_success_on_valid_response() {
        var holidayDto = new MassiveMarketHolidayDto("2026-07-03", "NYSE", "Independence Day", "early-close",
                "2026-07-03T13:30:00.000Z", "2026-07-03T17:00:00.000Z");
        when(massiveApiClient.fetchMarketHolidays()).thenReturn(List.of(holidayDto));

        var result = adapter.fetchMarketHolidays();

        assertThat(result).isInstanceOf(FetchMarketHolidaysResult.Success.class);
        var success = (FetchMarketHolidaysResult.Success) result;
        assertThat(success.marketHolidays()).hasSize(1);
        assertThat(success.marketHolidays().getFirst().date()).isEqualTo(LocalDate.of(2026, 7, 3));
        assertThat(success.marketHolidays().getFirst().open()).isEqualTo(Instant.parse("2026-07-03T13:30:00.000Z"));
        verify(massiveApiClient).fetchMarketHolidays();
    }

    @Test
    void fetch_exchanges_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.FORBIDDEN);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchExchanges("stocks", "us")).thenThrow(exception);

        var result = adapter.fetchExchanges(new RetrieveExchanges("stocks", "us"));

        assertThat(result).isInstanceOf(FetchExchangesResult.Failure.class);
        assertThat(((FetchExchangesResult.Failure) result).status()).isEqualTo(Response.Status.FORBIDDEN);
    }

    @Test
    void fetch_market_status_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.UNAUTHORIZED);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchMarketStatus()).thenThrow(exception);

        var result = adapter.fetchMarketStatus();

        assertThat(result).isInstanceOf(FetchMarketStatusResult.Failure.class);
        assertThat(((FetchMarketStatusResult.Failure) result).status()).isEqualTo(Response.Status.UNAUTHORIZED);
    }

    @Test
    void fetch_market_holidays_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.NOT_FOUND);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchMarketHolidays()).thenThrow(exception);

        var result = adapter.fetchMarketHolidays();

        assertThat(result).isInstanceOf(FetchMarketHolidaysResult.Failure.class);
        assertThat(((FetchMarketHolidaysResult.Failure) result).status()).isEqualTo(Response.Status.NOT_FOUND);
    }
}
