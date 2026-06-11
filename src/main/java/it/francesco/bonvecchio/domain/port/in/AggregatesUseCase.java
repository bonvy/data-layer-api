package it.francesco.bonvecchio.domain.port.in;

import it.francesco.bonvecchio.domain.model.FetchBarsResult;
import it.francesco.bonvecchio.domain.model.FetchDailySummaryResult;
import it.francesco.bonvecchio.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.domain.model.RetrieveDailySummary;
import it.francesco.bonvecchio.domain.model.RetrieveGroupedBars;
import it.francesco.bonvecchio.domain.model.RetrievePreviousBar;

public interface AggregatesUseCase {

    FetchBarsResult fetchCustomBars(RetrieveCustomBars retrieveCustomBars);

    FetchBarsResult fetchPreviousDayBar(RetrievePreviousBar retrievePreviousBar);

    FetchDailySummaryResult fetchDailySummary(RetrieveDailySummary retrieveDailySummary);

    FetchBarsResult fetchGroupedDailyBars(RetrieveGroupedBars retrieveGroupedBars);
}
