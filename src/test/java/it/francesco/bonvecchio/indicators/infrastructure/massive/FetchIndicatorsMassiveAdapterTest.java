package it.francesco.bonvecchio.indicators.infrastructure.massive;

import it.francesco.bonvecchio.indicators.domain.model.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.domain.model.FetchMacdResult;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveIndicators;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveMacdIndicators;
import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveIndicatorsResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMacdResponseDto;
import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.SeriesType;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class FetchIndicatorsMassiveAdapterTest {

    @Mock
    MassiveApiClient massiveApiClient;

    FetchIndicatorsMassiveAdapter adapter;

    private final RetrieveIndicators retrieveIndicators = new RetrieveIndicators(
            "AAPL", TimeSpan.DAY, true, 50, SeriesType.CLOSE, false, Order.DESC, 10);

    @BeforeEach
    void setUp() {
        adapter = new FetchIndicatorsMassiveAdapter(massiveApiClient, new IndicatorsMassiveMapperImpl());
    }

    private MassiveIndicatorsResponseDto sampleResponse() {
        var value = new MassiveIndicatorsResponseDto.IndicatorValue(1_700_000_000_000L, new BigDecimal("150.25"));
        return new MassiveIndicatorsResponseDto(
                new MassiveIndicatorsResponseDto.Results(
                        new MassiveIndicatorsResponseDto.UnderlyingData(List.of(), "url"),
                        List.of(value)),
                "OK", "req-1", null);
    }

    @Test
    void fetch_sma_data_returns_success_on_valid_response() {
        when(massiveApiClient.fetchSmaIndicators(eq("AAPL"), any())).thenReturn(sampleResponse());

        var result = adapter.fetchSmaData(retrieveIndicators);

        assertThat(result).isInstanceOf(FetchIndicatorsResult.Success.class);
        var success = (FetchIndicatorsResult.Success) result;
        assertThat(success.dataReport().values()).hasSize(1);
        assertThat(success.dataReport().values().getFirst().value()).isEqualByComparingTo("150.25");
        verify(massiveApiClient).fetchSmaIndicators(eq("AAPL"), any());
    }

    @Test
    void fetch_ema_data_returns_success_on_valid_response() {
        when(massiveApiClient.fetchEmaIndicators(eq("AAPL"), any())).thenReturn(sampleResponse());

        var result = adapter.fetchEmaData(retrieveIndicators);

        assertThat(result).isInstanceOf(FetchIndicatorsResult.Success.class);
        verify(massiveApiClient).fetchEmaIndicators(eq("AAPL"), any());
    }

    @Test
    void fetch_rsi_data_returns_success_on_valid_response() {
        when(massiveApiClient.fetchRsiIndicators(eq("AAPL"), any())).thenReturn(sampleResponse());

        var result = adapter.fetchRsiData(retrieveIndicators);

        assertThat(result).isInstanceOf(FetchIndicatorsResult.Success.class);
        verify(massiveApiClient).fetchRsiIndicators(eq("AAPL"), any());
    }

    @Test
    void fetch_macd_data_returns_success_on_valid_response() {
        var retrieveMacdIndicators = new RetrieveMacdIndicators(
                "AAPL", TimeSpan.DAY, true, 12, 26, 9, SeriesType.CLOSE, false, Order.DESC, 10);
        var macdValue = new MassiveMacdResponseDto.MacdValue(
                1_700_000_000_000L, new BigDecimal("2.5"), new BigDecimal("1.8"), new BigDecimal("0.7"));
        var response = new MassiveMacdResponseDto(
                new MassiveMacdResponseDto.Results(
                        new MassiveIndicatorsResponseDto.UnderlyingData(List.of(), "url"),
                        List.of(macdValue)),
                "OK", "req-1", null);
        when(massiveApiClient.fetchMacdIndicators(eq("AAPL"), any())).thenReturn(response);

        var result = adapter.fetchMacdData(retrieveMacdIndicators);

        assertThat(result).isInstanceOf(FetchMacdResult.Success.class);
        var success = (FetchMacdResult.Success) result;
        assertThat(success.macdDataReport().values()).hasSize(1);
        assertThat(success.macdDataReport().values().getFirst().value()).isEqualByComparingTo("2.5");
        assertThat(success.macdDataReport().values().getFirst().signal()).isEqualByComparingTo("1.8");
        assertThat(success.macdDataReport().values().getFirst().histogram()).isEqualByComparingTo("0.7");
        verify(massiveApiClient).fetchMacdIndicators(eq("AAPL"), any());
    }

    @Test
    void fetch_macd_data_returns_failure_on_web_application_exception() {
        var retrieveMacdIndicators = new RetrieveMacdIndicators(
                "AAPL", TimeSpan.DAY, true, 12, 26, 9, SeriesType.CLOSE, false, Order.DESC, 10);
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.NOT_FOUND);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchMacdIndicators(eq("AAPL"), any())).thenThrow(exception);

        var result = adapter.fetchMacdData(retrieveMacdIndicators);

        assertThat(result).isInstanceOf(FetchMacdResult.Failure.class);
        assertThat(((FetchMacdResult.Failure) result).status()).isEqualTo(Response.Status.NOT_FOUND);
    }

    @Test
    void fetch_sma_data_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.NOT_FOUND);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchSmaIndicators(eq("AAPL"), any())).thenThrow(exception);

        var result = adapter.fetchSmaData(retrieveIndicators);

        assertThat(result).isInstanceOf(FetchIndicatorsResult.Failure.class);
        assertThat(((FetchIndicatorsResult.Failure) result).status()).isEqualTo(Response.Status.NOT_FOUND);
    }
}
