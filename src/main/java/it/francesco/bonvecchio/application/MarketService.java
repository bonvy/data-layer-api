package it.francesco.bonvecchio.application;

import it.francesco.bonvecchio.domain.model.FetchExchangesResult;
import it.francesco.bonvecchio.domain.model.FetchMarketHolidaysResult;
import it.francesco.bonvecchio.domain.model.FetchMarketStatusResult;
import it.francesco.bonvecchio.domain.model.RetrieveExchanges;
import it.francesco.bonvecchio.domain.port.in.MarketUseCase;
import it.francesco.bonvecchio.domain.port.out.FetchMarketPort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
class MarketService implements MarketUseCase {

    private final FetchMarketPort fetchMarketPort;

    public MarketService(FetchMarketPort fetchMarketPort) {
        this.fetchMarketPort = fetchMarketPort;
    }

    @Override
    public FetchExchangesResult fetchExchanges(RetrieveExchanges retrieveExchanges) {
        return fetchMarketPort.fetchExchanges(retrieveExchanges);
    }

    @Override
    public FetchMarketStatusResult fetchMarketStatus() {
        return fetchMarketPort.fetchMarketStatus();
    }

    @Override
    public FetchMarketHolidaysResult fetchMarketHolidays() {
        return fetchMarketPort.fetchMarketHolidays();
    }
}
