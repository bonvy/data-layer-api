package it.francesco.bonvecchio.fundamentals.infrastructure.web;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortInterestResult;
import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortVolumeResult;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortInterest;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortVolume;
import it.francesco.bonvecchio.fundamentals.domain.model.ShortInterest;
import it.francesco.bonvecchio.fundamentals.domain.model.ShortVolume;
import it.francesco.bonvecchio.fundamentals.domain.port.in.FundamentalsUseCase;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@QuarkusTest
class FundamentalsResourceTest {

    @InjectMock
    FundamentalsUseCase fundamentalsUseCase;

    @Test
    void get_short_interest_returns_200_on_success() {
        var shortInterest = new ShortInterest("AAPL", 120_000_000L, 50_000_000L, 2.4, LocalDate.of(2026, 5, 29));
        when(fundamentalsUseCase.fetchShortInterest(any(RetrieveShortInterest.class)))
                .thenReturn(new FetchShortInterestResult.Success(List.of(shortInterest)));

        given()
                .when().get("/fundamentals/short-interest?ticker=AAPL&limit=10")
                .then()
                .statusCode(200)
                .body("[0].ticker", is("AAPL"))
                .body("[0].shortInterest", is(120_000_000))
                .body("[0].daysToCover", is(2.4f));
    }

    @Test
    void get_short_volume_returns_200_on_success() {
        var shortVolume = new ShortVolume("AAPL", LocalDate.of(2026, 6, 1), 20_000_000L, 50_000_000L, 0.4,
                null, null, null, null, null, null, null, null, null, null);
        when(fundamentalsUseCase.fetchShortVolume(any(RetrieveShortVolume.class)))
                .thenReturn(new FetchShortVolumeResult.Success(List.of(shortVolume)));

        given()
                .when().get("/fundamentals/short-volume?ticker=AAPL&date=2026-06-01")
                .then()
                .statusCode(200)
                .body("[0].ticker", is("AAPL"))
                .body("[0].shortVolumeRatio", is(0.4f));
    }

    @Test
    void get_short_interest_returns_failure_status() {
        when(fundamentalsUseCase.fetchShortInterest(any(RetrieveShortInterest.class)))
                .thenReturn(new FetchShortInterestResult.Failure("forbidden", Response.Status.FORBIDDEN));

        given()
                .when().get("/fundamentals/short-interest")
                .then()
                .statusCode(403);
    }

    @Test
    void get_short_volume_returns_failure_status() {
        when(fundamentalsUseCase.fetchShortVolume(any(RetrieveShortVolume.class)))
                .thenReturn(new FetchShortVolumeResult.Failure("not found", Response.Status.NOT_FOUND));

        given()
                .when().get("/fundamentals/short-volume")
                .then()
                .statusCode(404);
    }
}
