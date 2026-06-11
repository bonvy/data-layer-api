package it.francesco.bonvecchio.domain.port.in;

import it.francesco.bonvecchio.domain.model.FetchRelatedTickersResult;
import it.francesco.bonvecchio.domain.model.FetchTickerOverviewResult;
import it.francesco.bonvecchio.domain.model.FetchTickerTypesResult;
import it.francesco.bonvecchio.domain.model.FetchTickersResult;
import it.francesco.bonvecchio.domain.model.RetrieveTickerOverview;
import it.francesco.bonvecchio.domain.model.RetrieveTickerTypes;
import it.francesco.bonvecchio.domain.model.SearchTickers;

public interface TickersUseCase {

    FetchTickersResult fetchTickers(SearchTickers searchTickers);

    FetchTickerOverviewResult fetchTickerOverview(RetrieveTickerOverview retrieveTickerOverview);

    FetchTickerTypesResult fetchTickerTypes(RetrieveTickerTypes retrieveTickerTypes);

    FetchRelatedTickersResult fetchRelatedTickers(String ticker);
}
