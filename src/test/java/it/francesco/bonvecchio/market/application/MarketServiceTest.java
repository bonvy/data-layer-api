package it.francesco.bonvecchio.market.application;

import it.francesco.bonvecchio.market.domain.model.FetchExchangesResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketHolidaysResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketStatusResult;
import it.francesco.bonvecchio.market.domain.model.MarketStatus;
import it.francesco.bonvecchio.market.domain.model.RetrieveExchanges;
import it.francesco.bonvecchio.market.domain.port.out.FetchMarketPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MarketServiceTest {

    @Mock
    FetchMarketPort fetchMarketPort;

    MarketService marketService;

    @BeforeEach
    void setUp() {
        marketService = new MarketService(fetchMarketPort);
    }

    @Test
    void fetch_exchanges_delegates_to_port() {
        var retrieveExchanges = new RetrieveExchanges("stocks", "us");
        var expected = new FetchExchangesResult.Success(List.of());
        when(fetchMarketPort.fetchExchanges(retrieveExchanges)).thenReturn(expected);

        var result = marketService.fetchExchanges(retrieveExchanges);

        assertThat(result).isSameAs(expected);
        verify(fetchMarketPort).fetchExchanges(retrieveExchanges);
    }

    @Test
    void fetch_market_status_delegates_to_port() {
        var marketStatus = new MarketStatus(false, true, "extended-hours", "2026-01-02T08:00:00-05:00",
                new MarketStatus.CurrenciesStatus("open", "open"),
                new MarketStatus.ExchangesStatus("extended-hours", "extended-hours", "closed"),
                Map.of("s_and_p", "closed"));
        var expected = new FetchMarketStatusResult.Success(marketStatus);
        when(fetchMarketPort.fetchMarketStatus()).thenReturn(expected);

        var result = marketService.fetchMarketStatus();

        assertThat(result).isSameAs(expected);
        verify(fetchMarketPort).fetchMarketStatus();
    }

    @Test
    void fetch_market_holidays_delegates_to_port() {
        var expected = new FetchMarketHolidaysResult.Success(List.of());
        when(fetchMarketPort.fetchMarketHolidays()).thenReturn(expected);

        var result = marketService.fetchMarketHolidays();

        assertThat(result).isSameAs(expected);
        verify(fetchMarketPort).fetchMarketHolidays();
    }
}
