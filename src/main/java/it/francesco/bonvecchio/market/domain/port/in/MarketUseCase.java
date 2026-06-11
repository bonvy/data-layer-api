package it.francesco.bonvecchio.market.domain.port.in;

import it.francesco.bonvecchio.market.domain.model.FetchExchangesResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketHolidaysResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketStatusResult;
import it.francesco.bonvecchio.market.domain.model.RetrieveExchanges;

public interface MarketUseCase {

    FetchExchangesResult fetchExchanges(RetrieveExchanges retrieveExchanges);

    FetchMarketStatusResult fetchMarketStatus();

    FetchMarketHolidaysResult fetchMarketHolidays();
}
