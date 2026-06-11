package it.francesco.bonvecchio.market.domain.port.out;

import it.francesco.bonvecchio.market.domain.model.FetchExchangesResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketHolidaysResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketStatusResult;
import it.francesco.bonvecchio.market.domain.model.RetrieveExchanges;

public interface FetchMarketPort {

    FetchExchangesResult fetchExchanges(RetrieveExchanges retrieveExchanges);

    FetchMarketStatusResult fetchMarketStatus();

    FetchMarketHolidaysResult fetchMarketHolidays();
}
