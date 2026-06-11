package it.francesco.bonvecchio.aggregates.domain.port.out;

import it.francesco.bonvecchio.aggregates.domain.model.FetchBarsResult;
import it.francesco.bonvecchio.aggregates.domain.model.FetchDailySummaryResult;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveDailySummary;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveGroupedBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrievePreviousBar;

public interface FetchAggregatesPort {

    FetchBarsResult fetchCustomBars(RetrieveCustomBars retrieveCustomBars);

    FetchBarsResult fetchPreviousDayBar(RetrievePreviousBar retrievePreviousBar);

    FetchDailySummaryResult fetchDailySummary(RetrieveDailySummary retrieveDailySummary);

    FetchBarsResult fetchGroupedDailyBars(RetrieveGroupedBars retrieveGroupedBars);
}
