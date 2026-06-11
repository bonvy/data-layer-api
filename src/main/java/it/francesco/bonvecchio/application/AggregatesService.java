package it.francesco.bonvecchio.application;

import it.francesco.bonvecchio.domain.model.FetchBarsResult;
import it.francesco.bonvecchio.domain.model.FetchDailySummaryResult;
import it.francesco.bonvecchio.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.domain.model.RetrieveDailySummary;
import it.francesco.bonvecchio.domain.model.RetrieveGroupedBars;
import it.francesco.bonvecchio.domain.model.RetrievePreviousBar;
import it.francesco.bonvecchio.domain.port.in.AggregatesUseCase;
import it.francesco.bonvecchio.domain.port.out.FetchAggregatesPort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
class AggregatesService implements AggregatesUseCase {

    private final FetchAggregatesPort fetchAggregatesPort;

    public AggregatesService(FetchAggregatesPort fetchAggregatesPort) {
        this.fetchAggregatesPort = fetchAggregatesPort;
    }

    @Override
    public FetchBarsResult fetchCustomBars(RetrieveCustomBars retrieveCustomBars) {
        return fetchAggregatesPort.fetchCustomBars(retrieveCustomBars);
    }

    @Override
    public FetchBarsResult fetchPreviousDayBar(RetrievePreviousBar retrievePreviousBar) {
        return fetchAggregatesPort.fetchPreviousDayBar(retrievePreviousBar);
    }

    @Override
    public FetchDailySummaryResult fetchDailySummary(RetrieveDailySummary retrieveDailySummary) {
        return fetchAggregatesPort.fetchDailySummary(retrieveDailySummary);
    }

    @Override
    public FetchBarsResult fetchGroupedDailyBars(RetrieveGroupedBars retrieveGroupedBars) {
        return fetchAggregatesPort.fetchGroupedDailyBars(retrieveGroupedBars);
    }
}
