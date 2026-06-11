package it.francesco.bonvecchio.indicators.infrastructure.web;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import it.francesco.bonvecchio.indicators.domain.model.DataReport;
import it.francesco.bonvecchio.indicators.domain.model.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.domain.model.FetchMacdResult;
import it.francesco.bonvecchio.indicators.domain.model.MacdDataReport;
import it.francesco.bonvecchio.indicators.domain.model.MacdValue;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveIndicators;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveMacdIndicators;
import it.francesco.bonvecchio.indicators.domain.model.IndicatorValue;
import it.francesco.bonvecchio.indicators.domain.port.in.IndicatorsUseCase;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@QuarkusTest
class IndicatorsResourceTest {

    @InjectMock
    IndicatorsUseCase indicatorsUseCase;

    private FetchIndicatorsResult.Success sampleSuccess() {
        var indicatorValue = new IndicatorValue(Instant.ofEpochMilli(1_700_000_000_000L), new BigDecimal("150.25"));
        return new FetchIndicatorsResult.Success(new DataReport(List.of(), List.of(indicatorValue)));
    }

    @Test
    void get_sma_data_returns_200_on_success() {
        when(indicatorsUseCase.fetchSmaData(any(RetrieveIndicators.class))).thenReturn(sampleSuccess());

        given()
                .when().get("/indicators/fetch/sma/AAPL?timeSpan=day&window=50&seriesType=close&order=desc&limit=10")
                .then()
                .statusCode(200)
                .body("values[0].value", is(150.25f));
    }

    @Test
    void get_ema_data_returns_200_on_success() {
        when(indicatorsUseCase.fetchEmaData(any(RetrieveIndicators.class))).thenReturn(sampleSuccess());

        given()
                .when().get("/indicators/fetch/ema/AAPL?timeSpan=day&window=50&seriesType=close&order=desc&limit=10")
                .then()
                .statusCode(200)
                .body("values[0].value", is(150.25f));
    }

    @Test
    void get_rsi_data_returns_200_on_success() {
        when(indicatorsUseCase.fetchRsiData(any(RetrieveIndicators.class))).thenReturn(sampleSuccess());

        given()
                .when().get("/indicators/fetch/rsi/AAPL?timeSpan=day&window=14&seriesType=close&order=desc&limit=10")
                .then()
                .statusCode(200)
                .body("values[0].value", is(150.25f));
    }

    @Test
    void get_macd_data_returns_200_on_success() {
        var macdValue = new MacdValue(Instant.ofEpochMilli(1_700_000_000_000L),
                new BigDecimal("2.5"), new BigDecimal("1.8"), new BigDecimal("0.7"));
        when(indicatorsUseCase.fetchMacdData(any(RetrieveMacdIndicators.class)))
                .thenReturn(new FetchMacdResult.Success(new MacdDataReport(List.of(), List.of(macdValue))));

        given()
                .when().get("/indicators/fetch/macd/AAPL?timeSpan=day&shortWindow=12&longWindow=26&signalWindow=9&seriesType=close&order=desc&limit=10")
                .then()
                .statusCode(200)
                .body("values[0].value", is(2.5f))
                .body("values[0].signal", is(1.8f))
                .body("values[0].histogram", is(0.7f));
    }

    @Test
    void get_macd_data_returns_failure_status() {
        when(indicatorsUseCase.fetchMacdData(any(RetrieveMacdIndicators.class)))
                .thenReturn(new FetchMacdResult.Failure("not found", Response.Status.NOT_FOUND));

        given()
                .when().get("/indicators/fetch/macd/UNKNOWN")
                .then()
                .statusCode(404);
    }

    @Test
    void get_sma_data_returns_failure_status() {
        when(indicatorsUseCase.fetchSmaData(any(RetrieveIndicators.class)))
                .thenReturn(new FetchIndicatorsResult.Failure("not found", Response.Status.NOT_FOUND));

        given()
                .when().get("/indicators/fetch/sma/UNKNOWN")
                .then()
                .statusCode(404);
    }
}
