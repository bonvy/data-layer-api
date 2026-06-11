package it.francesco.bonvecchio.aggregates.infrastructure.web;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import it.francesco.bonvecchio.aggregates.domain.model.Bar;
import it.francesco.bonvecchio.aggregates.domain.model.BarsReport;
import it.francesco.bonvecchio.aggregates.domain.model.DailySummary;
import it.francesco.bonvecchio.aggregates.domain.model.FetchBarsResult;
import it.francesco.bonvecchio.aggregates.domain.model.FetchDailySummaryResult;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveDailySummary;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveGroupedBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrievePreviousBar;
import it.francesco.bonvecchio.aggregates.domain.port.in.AggregatesUseCase;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@QuarkusTest
class AggregatesResourceTest {

    @InjectMock
    AggregatesUseCase aggregatesUseCase;

    private FetchBarsResult.Success sampleBarsSuccess() {
        var bar = new Bar("AAPL", 1000.0, new BigDecimal("150.5"), new BigDecimal("149"),
                new BigDecimal("151"), new BigDecimal("152"), new BigDecimal("148"),
                Instant.ofEpochMilli(1_700_000_000_000L), 500L, null);
        return new FetchBarsResult.Success(new BarsReport("AAPL", 1, 1, true, List.of(bar)));
    }

    @Test
    void get_custom_bars_returns_200_on_success() {
        when(aggregatesUseCase.fetchCustomBars(any(RetrieveCustomBars.class))).thenReturn(sampleBarsSuccess());

        given()
                .when().get("/aggregates/bars/AAPL/range/1/day/2026-01-01/2026-01-31?adjusted=true&sort=asc&limit=100")
                .then()
                .statusCode(200)
                .body("ticker", is("AAPL"))
                .body("bars[0].open", is(149));
    }

    @Test
    void get_previous_day_bar_returns_200_on_success() {
        when(aggregatesUseCase.fetchPreviousDayBar(any(RetrievePreviousBar.class))).thenReturn(sampleBarsSuccess());

        given()
                .when().get("/aggregates/bars/AAPL/previous")
                .then()
                .statusCode(200)
                .body("ticker", is("AAPL"));
    }

    @Test
    void get_daily_summary_returns_200_on_success() {
        var summary = new DailySummary("AAPL", LocalDate.of(2026, 1, 2), new BigDecimal("150"),
                new BigDecimal("152"), new BigDecimal("149"), new BigDecimal("151"), 1000.0,
                new BigDecimal("151.5"), new BigDecimal("149.5"), null);
        when(aggregatesUseCase.fetchDailySummary(any(RetrieveDailySummary.class)))
                .thenReturn(new FetchDailySummaryResult.Success(summary));

        given()
                .when().get("/aggregates/daily/AAPL/2026-01-02")
                .then()
                .statusCode(200)
                .body("symbol", is("AAPL"))
                .body("close", is(151));
    }

    @Test
    void get_grouped_daily_bars_returns_200_on_success() {
        when(aggregatesUseCase.fetchGroupedDailyBars(any(RetrieveGroupedBars.class))).thenReturn(sampleBarsSuccess());

        given()
                .when().get("/aggregates/grouped/2026-01-02?includeOtc=true")
                .then()
                .statusCode(200)
                .body("bars[0].ticker", is("AAPL"));
    }

    @Test
    void get_previous_day_bar_returns_failure_status() {
        when(aggregatesUseCase.fetchPreviousDayBar(any(RetrievePreviousBar.class)))
                .thenReturn(new FetchBarsResult.Failure("not found", Response.Status.NOT_FOUND));

        given()
                .when().get("/aggregates/bars/UNKNOWN/previous")
                .then()
                .statusCode(404);
    }
}
