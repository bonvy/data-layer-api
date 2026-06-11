package it.francesco.bonvecchio.aggregates.infrastructure.massive;

import it.francesco.bonvecchio.aggregates.domain.model.FetchBarsResult;
import it.francesco.bonvecchio.aggregates.domain.model.FetchDailySummaryResult;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveDailySummary;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveGroupedBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrievePreviousBar;
import it.francesco.bonvecchio.aggregates.domain.port.out.FetchAggregatesPort;
import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveAggregatesResponseDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Supplier;

@ApplicationScoped
class FetchAggregatesMassiveAdapter implements FetchAggregatesPort {

    private final MassiveApiClient massiveApiClient;
    private final AggregatesMassiveMapper aggregatesMassiveMapper;
    private static final Logger logger = LoggerFactory.getLogger(FetchAggregatesMassiveAdapter.class);

    public FetchAggregatesMassiveAdapter(@RestClient MassiveApiClient massiveApiClient, AggregatesMassiveMapper aggregatesMassiveMapper) {
        this.massiveApiClient = massiveApiClient;
        this.aggregatesMassiveMapper = aggregatesMassiveMapper;
    }

    @Override
    public FetchBarsResult fetchCustomBars(RetrieveCustomBars retrieveCustomBars) {
        var params = aggregatesMassiveMapper.toMassiveCustomBarsRequestParamDto(retrieveCustomBars);
        return handleBars(() -> massiveApiClient.fetchCustomBars(
                retrieveCustomBars.ticker(),
                retrieveCustomBars.multiplier(),
                retrieveCustomBars.timeSpan(),
                retrieveCustomBars.from().toString(),
                retrieveCustomBars.to().toString(),
                params));
    }

    @Override
    public FetchBarsResult fetchPreviousDayBar(RetrievePreviousBar retrievePreviousBar) {
        return handleBars(() -> massiveApiClient.fetchPreviousDayBar(retrievePreviousBar.ticker(), retrievePreviousBar.adjusted()));
    }

    @Override
    public FetchDailySummaryResult fetchDailySummary(RetrieveDailySummary retrieveDailySummary) {
        try {
            var response = massiveApiClient.fetchDailyOpenClose(
                    retrieveDailySummary.ticker(),
                    retrieveDailySummary.date().toString(),
                    retrieveDailySummary.adjusted());
            return new FetchDailySummaryResult.Success(aggregatesMassiveMapper.toDailySummary(response));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching daily summary", e);
            return new FetchDailySummaryResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }

    @Override
    public FetchBarsResult fetchGroupedDailyBars(RetrieveGroupedBars retrieveGroupedBars) {
        return handleBars(() -> massiveApiClient.fetchGroupedDailyBars(
                retrieveGroupedBars.date().toString(),
                retrieveGroupedBars.adjusted(),
                retrieveGroupedBars.includeOtc()));
    }

    private FetchBarsResult handleBars(Supplier<MassiveAggregatesResponseDto> fetch) {
        try {
            var response = fetch.get();
            var model = aggregatesMassiveMapper.toBarsReport(response);
            return new FetchBarsResult.Success(model);
        } catch (WebApplicationException e) {
            logger.error("Error while fetching aggregates", e);
            return new FetchBarsResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }
}
