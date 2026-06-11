package it.francesco.bonvecchio.domain.port.in;

import it.francesco.bonvecchio.domain.model.FetchExchangesResult;
import it.francesco.bonvecchio.domain.model.FetchMarketHolidaysResult;
import it.francesco.bonvecchio.domain.model.FetchMarketStatusResult;
import it.francesco.bonvecchio.domain.model.RetrieveExchanges;

public interface MarketUseCase {

    FetchExchangesResult fetchExchanges(RetrieveExchanges retrieveExchanges);

    FetchMarketStatusResult fetchMarketStatus();

    FetchMarketHolidaysResult fetchMarketHolidays();
}
