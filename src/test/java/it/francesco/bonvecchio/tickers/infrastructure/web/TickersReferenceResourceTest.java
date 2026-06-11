package it.francesco.bonvecchio.tickers.infrastructure.web;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import it.francesco.bonvecchio.shared.domain.Market;
import it.francesco.bonvecchio.tickers.domain.model.FetchRelatedTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerOverviewResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerTypesResult;
import it.francesco.bonvecchio.tickers.domain.model.RelatedTickers;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerOverview;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerTypes;
import it.francesco.bonvecchio.tickers.domain.model.TickerOverview;
import it.francesco.bonvecchio.tickers.domain.model.TickerType;
import it.francesco.bonvecchio.tickers.domain.port.in.TickersUseCase;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@QuarkusTest
class TickersReferenceResourceTest {

    @InjectMock
    TickersUseCase tickersUseCase;

    private TickerOverview sampleOverview() {
        return new TickerOverview(true,
                new TickerOverview.Address("One Apple Park Way", "Cupertino", "95014", "CA"),
                new TickerOverview.Branding("icon-url", "logo-url"),
                "0000320193", "BBG000B9XRY4", "usd", null, "Apple designs smartphones.",
                "https://www.apple.com", LocalDate.of(1980, 12, 12), "us", Market.STOCKS,
                3_000_000_000_000.0, "Apple Inc.", "(408) 996-1010", "XNAS", 100.0,
                "BBG001S5N8V8", 15_000_000_000L, "3571", "ELECTRONIC COMPUTERS", "AAPL",
                "AAPL", null, 150_000L, "CS", 15_500_000_000L);
    }

    @Test
    void get_ticker_overview_returns_200_on_success() {
        when(tickersUseCase.fetchTickerOverview(any(RetrieveTickerOverview.class)))
                .thenReturn(new FetchTickerOverviewResult.Success(sampleOverview()));

        given()
                .when().get("/tickers/AAPL/overview?date=2026-01-02")
                .then()
                .statusCode(200)
                .body("ticker", is("AAPL"))
                .body("market", is("stocks"))
                .body("address.city", is("Cupertino"));
    }

    @Test
    void get_ticker_overview_returns_failure_status() {
        when(tickersUseCase.fetchTickerOverview(any(RetrieveTickerOverview.class)))
                .thenReturn(new FetchTickerOverviewResult.Failure("not found", Response.Status.NOT_FOUND));

        given()
                .when().get("/tickers/UNKNOWN/overview")
                .then()
                .statusCode(404);
    }

    @Test
    void get_ticker_types_returns_200_on_success() {
        when(tickersUseCase.fetchTickerTypes(any(RetrieveTickerTypes.class)))
                .thenReturn(new FetchTickerTypesResult.Success(List.of(new TickerType("stocks", "CS", "Common Stock", "us"))));

        given()
                .when().get("/tickers/types?assetClass=stocks&locale=us")
                .then()
                .statusCode(200)
                .body("[0].code", is("CS"))
                .body("[0].description", is("Common Stock"));
    }

    @Test
    void get_related_tickers_returns_200_on_success() {
        when(tickersUseCase.fetchRelatedTickers(anyString()))
                .thenReturn(new FetchRelatedTickersResult.Success(new RelatedTickers("AAPL", List.of("MSFT", "GOOGL"))));

        given()
                .when().get("/tickers/AAPL/related")
                .then()
                .statusCode(200)
                .body("ticker", is("AAPL"))
                .body("related[0]", is("MSFT"));
    }
}
