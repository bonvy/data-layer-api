package it.francesco.bonvecchio.tickers.application;

import it.francesco.bonvecchio.shared.domain.Market;
import it.francesco.bonvecchio.tickers.domain.model.FetchRelatedTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerOverviewResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerTypesResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.RelatedTickers;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerOverview;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerTypes;
import it.francesco.bonvecchio.tickers.domain.model.SearchTickers;
import it.francesco.bonvecchio.tickers.domain.model.Ticker;
import it.francesco.bonvecchio.tickers.domain.port.out.FetchTickersPort;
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
class TickersServiceTest {

    @Mock
    FetchTickersPort fetchTickersPort;

    TickersService tickersService;

    @BeforeEach
    void setUp() {
        tickersService = new TickersService(fetchTickersPort);
    }

    @Test
    void fetch_tickers_delegates_to_port_and_returns_found_result() {
        var searchTickers = new SearchTickers("AAPL", null, Market.STOCKS, null, true);
        var ticker = new Ticker(true, "0000320193", "usd", "2026-01-01T00:00:00Z", "us",
                Market.STOCKS, "Apple Inc.", "XNAS", "AAPL", "CS");
        var expected = new FetchTickersResult.Found(List.of(ticker));
        when(fetchTickersPort.fetchTickers(searchTickers)).thenReturn(expected);

        var result = tickersService.fetchTickers(searchTickers);

        assertThat(result).isSameAs(expected);
        verify(fetchTickersPort).fetchTickers(searchTickers);
    }

    @Test
    void fetch_tickers_returns_bad_request_result_unchanged() {
        var searchTickers = new SearchTickers(null, "apple", null, null, true);
        var expected = new FetchTickersResult.BadRequest(searchTickers);
        when(fetchTickersPort.fetchTickers(searchTickers)).thenReturn(expected);

        var result = tickersService.fetchTickers(searchTickers);

        assertThat(result).isSameAs(expected);
    }

    @Test
    void fetch_ticker_overview_delegates_to_port() {
        var retrieveTickerOverview = new RetrieveTickerOverview("AAPL", null);
        var expected = new FetchTickerOverviewResult.Failure("not found", Response.Status.NOT_FOUND);
        when(fetchTickersPort.fetchTickerOverview(retrieveTickerOverview)).thenReturn(expected);

        var result = tickersService.fetchTickerOverview(retrieveTickerOverview);

        assertThat(result).isSameAs(expected);
        verify(fetchTickersPort).fetchTickerOverview(retrieveTickerOverview);
    }

    @Test
    void fetch_ticker_types_delegates_to_port() {
        var retrieveTickerTypes = new RetrieveTickerTypes("stocks", "us");
        var expected = new FetchTickerTypesResult.Success(List.of());
        when(fetchTickersPort.fetchTickerTypes(retrieveTickerTypes)).thenReturn(expected);

        var result = tickersService.fetchTickerTypes(retrieveTickerTypes);

        assertThat(result).isSameAs(expected);
        verify(fetchTickersPort).fetchTickerTypes(retrieveTickerTypes);
    }

    @Test
    void fetch_related_tickers_delegates_to_port() {
        var expected = new FetchRelatedTickersResult.Success(new RelatedTickers("AAPL", List.of("MSFT")));
        when(fetchTickersPort.fetchRelatedTickers("AAPL")).thenReturn(expected);

        var result = tickersService.fetchRelatedTickers("AAPL");

        assertThat(result).isSameAs(expected);
        verify(fetchTickersPort).fetchRelatedTickers("AAPL");
    }
}
