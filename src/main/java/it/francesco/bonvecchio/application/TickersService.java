package it.francesco.bonvecchio.application;

import it.francesco.bonvecchio.domain.model.FetchRelatedTickersResult;
import it.francesco.bonvecchio.domain.model.FetchTickerOverviewResult;
import it.francesco.bonvecchio.domain.model.FetchTickerTypesResult;
import it.francesco.bonvecchio.domain.model.FetchTickersResult;
import it.francesco.bonvecchio.domain.model.RetrieveTickerOverview;
import it.francesco.bonvecchio.domain.model.RetrieveTickerTypes;
import it.francesco.bonvecchio.domain.model.SearchTickers;
import it.francesco.bonvecchio.domain.port.in.TickersUseCase;
import it.francesco.bonvecchio.domain.port.out.FetchTickersPort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
class TickersService implements TickersUseCase {

    private final FetchTickersPort fetchTickersPort;

    public TickersService(FetchTickersPort fetchTickersPort) {
        this.fetchTickersPort = fetchTickersPort;
    }

    @Override
    public FetchTickersResult fetchTickers(SearchTickers searchTickers) {
        return fetchTickersPort.fetchTickers(searchTickers);
    }

    @Override
    public FetchTickerOverviewResult fetchTickerOverview(RetrieveTickerOverview retrieveTickerOverview) {
        return fetchTickersPort.fetchTickerOverview(retrieveTickerOverview);
    }

    @Override
    public FetchTickerTypesResult fetchTickerTypes(RetrieveTickerTypes retrieveTickerTypes) {
        return fetchTickersPort.fetchTickerTypes(retrieveTickerTypes);
    }

    @Override
    public FetchRelatedTickersResult fetchRelatedTickers(String ticker) {
        return fetchTickersPort.fetchRelatedTickers(ticker);
    }
}
