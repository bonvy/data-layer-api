package it.francesco.bonvecchio.domain.port.out;

import it.francesco.bonvecchio.domain.model.FetchExchangesResult;
import it.francesco.bonvecchio.domain.model.FetchMarketHolidaysResult;
import it.francesco.bonvecchio.domain.model.FetchMarketStatusResult;
import it.francesco.bonvecchio.domain.model.RetrieveExchanges;

public interface FetchMarketPort {

    FetchExchangesResult fetchExchanges(RetrieveExchanges retrieveExchanges);

    FetchMarketStatusResult fetchMarketStatus();

    FetchMarketHolidaysResult fetchMarketHolidays();
}
