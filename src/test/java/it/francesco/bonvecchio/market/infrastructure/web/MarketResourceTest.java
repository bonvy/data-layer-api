package it.francesco.bonvecchio.market.infrastructure.web;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import it.francesco.bonvecchio.market.domain.model.Exchange;
import it.francesco.bonvecchio.market.domain.model.FetchExchangesResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketHolidaysResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketStatusResult;
import it.francesco.bonvecchio.market.domain.model.MarketHoliday;
import it.francesco.bonvecchio.market.domain.model.MarketStatus;
import it.francesco.bonvecchio.market.domain.model.RetrieveExchanges;
import it.francesco.bonvecchio.market.domain.port.in.MarketUseCase;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@QuarkusTest
class MarketResourceTest {

    @InjectMock
    MarketUseCase marketUseCase;

    @Test
    void get_exchanges_returns_200_on_success() {
        var exchange = new Exchange(1L, "XNAS", "Nasdaq", "XNAS", "XNAS", "T",
                "stocks", "us", "exchange", "https://www.nasdaq.com");
        when(marketUseCase.fetchExchanges(any(RetrieveExchanges.class)))
                .thenReturn(new FetchExchangesResult.Success(List.of(exchange)));

        given()
                .when().get("/market/exchanges?assetClass=stocks&locale=us")
                .then()
                .statusCode(200)
                .body("[0].name", is("Nasdaq"))
                .body("[0].assetClass", is("stocks"));
    }

    @Test
    void get_market_status_returns_200_on_success() {
        var marketStatus = new MarketStatus(false, true, "extended-hours", "2026-01-02T08:00:00-05:00",
                new MarketStatus.CurrenciesStatus("open", "open"),
                new MarketStatus.ExchangesStatus("extended-hours", "extended-hours", "closed"),
                Map.of("s_and_p", "closed"));
        when(marketUseCase.fetchMarketStatus())
                .thenReturn(new FetchMarketStatusResult.Success(marketStatus));

        given()
                .when().get("/market/status")
                .then()
                .statusCode(200)
                .body("market", is("extended-hours"))
                .body("exchanges.nyse", is("extended-hours"));
    }

    @Test
    void get_market_holidays_returns_200_on_success() {
        var holiday = new MarketHoliday(LocalDate.of(2026, 7, 3), "NYSE", "Independence Day", "early-close",
                Instant.parse("2026-07-03T13:30:00Z"), Instant.parse("2026-07-03T17:00:00Z"));
        when(marketUseCase.fetchMarketHolidays())
                .thenReturn(new FetchMarketHolidaysResult.Success(List.of(holiday)));

        given()
                .when().get("/market/holidays")
                .then()
                .statusCode(200)
                .body("[0].exchange", is("NYSE"))
                .body("[0].name", is("Independence Day"));
    }

    @Test
    void get_exchanges_returns_failure_status() {
        when(marketUseCase.fetchExchanges(any(RetrieveExchanges.class)))
                .thenReturn(new FetchExchangesResult.Failure("forbidden", Response.Status.FORBIDDEN));

        given()
                .when().get("/market/exchanges")
                .then()
                .statusCode(403);
    }

    @Test
    void get_market_status_returns_failure_status() {
        when(marketUseCase.fetchMarketStatus())
                .thenReturn(new FetchMarketStatusResult.Failure("unauthorized", Response.Status.UNAUTHORIZED));

        given()
                .when().get("/market/status")
                .then()
                .statusCode(401);
    }
}
