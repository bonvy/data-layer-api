package it.francesco.bonvecchio.tickers.infrastructure.web;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import it.francesco.bonvecchio.shared.domain.Market;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.SearchTickers;
import it.francesco.bonvecchio.tickers.domain.model.Ticker;
import it.francesco.bonvecchio.tickers.domain.port.in.TickersUseCase;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@QuarkusTest
class TickersResourceTest {

    @InjectMock
    TickersUseCase tickersUseCase;

    @Test
    void search_returns_200_with_tickers_when_found() {
        var ticker = new Ticker(true, "0000320193", "usd", "2026-01-01T00:00:00Z", "us",
                Market.STOCKS, "Apple Inc.", "XNAS", "AAPL", "CS");
        when(tickersUseCase.fetchTickers(any(SearchTickers.class)))
                .thenReturn(new FetchTickersResult.Found(List.of(ticker)));

        given()
                .when().get("/tickers/search?ticker=AAPL&market=stocks")
                .then()
                .statusCode(200)
                .body("[0].ticker", is("AAPL"))
                .body("[0].market", is("stocks"))
                .body("[0].name", is("Apple Inc."));
    }

    @Test
    void search_returns_400_when_bad_request() {
        when(tickersUseCase.fetchTickers(any(SearchTickers.class)))
                .thenAnswer(invocation -> new FetchTickersResult.BadRequest(invocation.getArgument(0)));

        given()
                .when().get("/tickers/search?type=bogus")
                .then()
                .statusCode(400);
    }
}
