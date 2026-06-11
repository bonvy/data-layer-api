package it.francesco.bonvecchio.aggregates.infrastructure.web;

import it.francesco.bonvecchio.aggregates.domain.model.FetchBarsResult;
import it.francesco.bonvecchio.aggregates.domain.model.FetchDailySummaryResult;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveDailySummary;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveGroupedBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrievePreviousBar;
import it.francesco.bonvecchio.aggregates.domain.port.in.AggregatesUseCase;
import it.francesco.bonvecchio.aggregates.infrastructure.web.dto.RetrieveBarsQueryDto;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;
import java.util.function.Function;

@Path("/aggregates")
@Produces(MediaType.APPLICATION_JSON)
class AggregatesResource {

    private final AggregatesUseCase aggregatesUseCase;
    private final AggregatesWebMapper aggregatesWebMapper;

    private final Function<FetchBarsResult, Response> handleFetchBarsResult;
    private final Function<FetchDailySummaryResult, Response> handleFetchDailySummaryResult;

    public AggregatesResource(AggregatesUseCase aggregatesUseCase, AggregatesWebMapper aggregatesWebMapper) {
        this.aggregatesUseCase = aggregatesUseCase;
        this.aggregatesWebMapper = aggregatesWebMapper;

        handleFetchBarsResult = (result) -> switch (result) {
            case FetchBarsResult.Success(var data) -> Response.ok(data).build();
            case FetchBarsResult.Failure(var message, var status) -> Response.status(status).build();
        };

        handleFetchDailySummaryResult = (result) -> switch (result) {
            case FetchDailySummaryResult.Success(var data) -> Response.ok(data).build();
            case FetchDailySummaryResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }

    @GET
    @Path("bars/{ticker}/range/{multiplier}/{timespan}/{from}/{to}")
    public Response getCustomBars(@PathParam("ticker") String ticker,
                                  @PathParam("multiplier") int multiplier,
                                  @PathParam("timespan") TimeSpan timeSpan,
                                  @PathParam("from") LocalDate from,
                                  @PathParam("to") LocalDate to,
                                  @BeanParam @Valid RetrieveBarsQueryDto dto) {
        var retrieveCustomBars = aggregatesWebMapper.toRetrieveCustomBarsFromDto(ticker, multiplier, timeSpan, from, to, dto);
        return handleFetchBarsResult.apply(aggregatesUseCase.fetchCustomBars(retrieveCustomBars));
    }

    @GET
    @Path("bars/{ticker}/previous")
    public Response getPreviousDayBar(@PathParam("ticker") String ticker,
                                      @QueryParam("adjusted") @DefaultValue("true") boolean adjusted) {
        return handleFetchBarsResult.apply(aggregatesUseCase.fetchPreviousDayBar(new RetrievePreviousBar(ticker, adjusted)));
    }

    @GET
    @Path("daily/{ticker}/{date}")
    public Response getDailySummary(@PathParam("ticker") String ticker,
                                    @PathParam("date") LocalDate date,
                                    @QueryParam("adjusted") @DefaultValue("true") boolean adjusted) {
        return handleFetchDailySummaryResult.apply(aggregatesUseCase.fetchDailySummary(new RetrieveDailySummary(ticker, date, adjusted)));
    }

    @GET
    @Path("grouped/{date}")
    public Response getGroupedDailyBars(@PathParam("date") LocalDate date,
                                        @QueryParam("adjusted") @DefaultValue("true") boolean adjusted,
                                        @QueryParam("includeOtc") boolean includeOtc) {
        return handleFetchBarsResult.apply(aggregatesUseCase.fetchGroupedDailyBars(new RetrieveGroupedBars(date, adjusted, includeOtc)));
    }
}
