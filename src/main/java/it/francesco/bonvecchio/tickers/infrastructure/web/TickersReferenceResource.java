package it.francesco.bonvecchio.tickers.infrastructure.web;

import it.francesco.bonvecchio.tickers.domain.model.FetchRelatedTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerOverviewResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerTypesResult;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerOverview;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerTypes;
import it.francesco.bonvecchio.tickers.domain.port.in.TickersUseCase;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;

@Path("/tickers")
@Produces(MediaType.APPLICATION_JSON)
class TickersReferenceResource {

    private final TickersUseCase tickersUseCase;

    public TickersReferenceResource(TickersUseCase tickersUseCase) {
        this.tickersUseCase = tickersUseCase;
    }

    @GET
    @Path("types")
    public Response getTickerTypes(@QueryParam("assetClass") String assetClass, @QueryParam("locale") String locale) {
        return switch (tickersUseCase.fetchTickerTypes(new RetrieveTickerTypes(assetClass, locale))) {
            case FetchTickerTypesResult.Success(var tickerTypes) -> Response.ok(tickerTypes).build();
            case FetchTickerTypesResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }

    @GET
    @Path("{ticker}/overview")
    public Response getTickerOverview(@PathParam("ticker") String ticker, @QueryParam("date") LocalDate date) {
        return switch (tickersUseCase.fetchTickerOverview(new RetrieveTickerOverview(ticker, date))) {
            case FetchTickerOverviewResult.Success(var tickerOverview) -> Response.ok(tickerOverview).build();
            case FetchTickerOverviewResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }

    @GET
    @Path("{ticker}/related")
    public Response getRelatedTickers(@PathParam("ticker") String ticker) {
        return switch (tickersUseCase.fetchRelatedTickers(ticker)) {
            case FetchRelatedTickersResult.Success(var relatedTickers) -> Response.ok(relatedTickers).build();
            case FetchRelatedTickersResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }
}
