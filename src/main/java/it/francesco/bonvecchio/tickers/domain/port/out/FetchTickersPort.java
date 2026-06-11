package it.francesco.bonvecchio.tickers.domain.port.out;

import it.francesco.bonvecchio.tickers.domain.model.FetchRelatedTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerOverviewResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerTypesResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerOverview;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerTypes;
import it.francesco.bonvecchio.tickers.domain.model.SearchTickers;

public interface FetchTickersPort {

    FetchTickersResult fetchTickers(SearchTickers searchTickers);

    FetchTickerOverviewResult fetchTickerOverview(RetrieveTickerOverview retrieveTickerOverview);

    FetchTickerTypesResult fetchTickerTypes(RetrieveTickerTypes retrieveTickerTypes);

    FetchRelatedTickersResult fetchRelatedTickers(String ticker);
}
