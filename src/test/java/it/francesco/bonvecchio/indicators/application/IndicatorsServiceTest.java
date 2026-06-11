package it.francesco.bonvecchio.indicators.application;

import it.francesco.bonvecchio.indicators.domain.model.DataReport;
import it.francesco.bonvecchio.indicators.domain.model.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.domain.model.FetchMacdResult;
import it.francesco.bonvecchio.indicators.domain.model.MacdDataReport;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveIndicators;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveMacdIndicators;
import it.francesco.bonvecchio.indicators.domain.port.out.FetchIndicatorsPort;
import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.SeriesType;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class IndicatorsServiceTest {

    @Mock
    FetchIndicatorsPort fetchIndicatorsPort;

    IndicatorsService indicatorsService;

    private final RetrieveIndicators retrieveIndicators = new RetrieveIndicators(
            "AAPL", TimeSpan.DAY, true, 50, SeriesType.CLOSE, false, Order.DESC, 10);

    @BeforeEach
    void setUp() {
        indicatorsService = new IndicatorsService(fetchIndicatorsPort);
    }

    @Test
    void fetch_sma_data_delegates_to_port() {
        var expected = new FetchIndicatorsResult.Success(new DataReport(List.of(), List.of()));
        when(fetchIndicatorsPort.fetchSmaData(retrieveIndicators)).thenReturn(expected);

        var result = indicatorsService.fetchSmaData(retrieveIndicators);

        assertThat(result).isSameAs(expected);
        verify(fetchIndicatorsPort).fetchSmaData(retrieveIndicators);
    }

    @Test
    void fetch_ema_data_delegates_to_port() {
        var expected = new FetchIndicatorsResult.Failure("not found", Response.Status.NOT_FOUND);
        when(fetchIndicatorsPort.fetchEmaData(retrieveIndicators)).thenReturn(expected);

        var result = indicatorsService.fetchEmaData(retrieveIndicators);

        assertThat(result).isSameAs(expected);
        verify(fetchIndicatorsPort).fetchEmaData(retrieveIndicators);
    }

    @Test
    void fetch_rsi_data_delegates_to_port() {
        var expected = new FetchIndicatorsResult.Success(new DataReport(List.of(), List.of()));
        when(fetchIndicatorsPort.fetchRsiData(retrieveIndicators)).thenReturn(expected);

        var result = indicatorsService.fetchRsiData(retrieveIndicators);

        assertThat(result).isSameAs(expected);
        verify(fetchIndicatorsPort).fetchRsiData(retrieveIndicators);
    }

    @Test
    void fetch_macd_data_delegates_to_port() {
        var retrieveMacdIndicators = new RetrieveMacdIndicators(
                "AAPL", TimeSpan.DAY, true, 12, 26, 9, SeriesType.CLOSE, false, Order.DESC, 10);
        var expected = new FetchMacdResult.Success(new MacdDataReport(List.of(), List.of()));
        when(fetchIndicatorsPort.fetchMacdData(retrieveMacdIndicators)).thenReturn(expected);

        var result = indicatorsService.fetchMacdData(retrieveMacdIndicators);

        assertThat(result).isSameAs(expected);
        verify(fetchIndicatorsPort).fetchMacdData(retrieveMacdIndicators);
    }
}
