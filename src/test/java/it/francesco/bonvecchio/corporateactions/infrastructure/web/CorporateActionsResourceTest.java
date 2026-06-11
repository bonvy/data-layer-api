package it.francesco.bonvecchio.corporateactions.infrastructure.web;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import it.francesco.bonvecchio.corporateactions.domain.model.Dividend;
import it.francesco.bonvecchio.corporateactions.domain.model.FetchDividendsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.FetchSplitsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveDividends;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveSplits;
import it.francesco.bonvecchio.corporateactions.domain.model.Split;
import it.francesco.bonvecchio.corporateactions.domain.port.in.CorporateActionsUseCase;
import it.francesco.bonvecchio.shared.domain.AdjustmentType;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@QuarkusTest
class CorporateActionsResourceTest {

    @InjectMock
    CorporateActionsUseCase corporateActionsUseCase;

    @Test
    void get_splits_returns_200_on_success() {
        var split = new Split("split-1", "AAPL", AdjustmentType.FORWARD_SPLIT,
                LocalDate.of(2020, 8, 31), new BigDecimal("1"), new BigDecimal("4"), new BigDecimal("0.25"));
        when(corporateActionsUseCase.fetchSplits(any(RetrieveSplits.class)))
                .thenReturn(new FetchSplitsResult.Success(List.of(split)));

        given()
                .when().get("/corporate-actions/splits?ticker=AAPL&adjustmentType=forward_split&limit=10")
                .then()
                .statusCode(200)
                .body("[0].ticker", is("AAPL"))
                .body("[0].adjustmentType", is("forward_split"));
    }

    @Test
    void get_dividends_returns_200_on_success() {
        var dividend = new Dividend("div-1", "AAPL", new BigDecimal("0.24"), "USD",
                LocalDate.of(2026, 1, 29), "regular", LocalDate.of(2026, 2, 10), 4,
                LocalDate.of(2026, 2, 13), LocalDate.of(2026, 2, 10),
                new BigDecimal("0.24"), new BigDecimal("1"));
        when(corporateActionsUseCase.fetchDividends(any(RetrieveDividends.class)))
                .thenReturn(new FetchDividendsResult.Success(List.of(dividend)));

        given()
                .when().get("/corporate-actions/dividends?ticker=AAPL&frequency=4")
                .then()
                .statusCode(200)
                .body("[0].ticker", is("AAPL"))
                .body("[0].distributionType", is("regular"));
    }

    @Test
    void get_splits_returns_failure_status() {
        when(corporateActionsUseCase.fetchSplits(any(RetrieveSplits.class)))
                .thenReturn(new FetchSplitsResult.Failure("forbidden", Response.Status.FORBIDDEN));

        given()
                .when().get("/corporate-actions/splits")
                .then()
                .statusCode(403);
    }

    @Test
    void get_dividends_returns_failure_status() {
        when(corporateActionsUseCase.fetchDividends(any(RetrieveDividends.class)))
                .thenReturn(new FetchDividendsResult.Failure("not found", Response.Status.NOT_FOUND));

        given()
                .when().get("/corporate-actions/dividends")
                .then()
                .statusCode(404);
    }
}
