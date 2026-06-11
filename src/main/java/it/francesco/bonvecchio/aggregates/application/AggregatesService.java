package it.francesco.bonvecchio.aggregates.application;

import it.francesco.bonvecchio.aggregates.domain.model.FetchBarsResult;
import it.francesco.bonvecchio.aggregates.domain.model.FetchDailySummaryResult;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveDailySummary;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveGroupedBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrievePreviousBar;
import it.francesco.bonvecchio.aggregates.domain.port.in.AggregatesUseCase;
import it.francesco.bonvecchio.aggregates.domain.port.out.FetchAggregatesPort;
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
