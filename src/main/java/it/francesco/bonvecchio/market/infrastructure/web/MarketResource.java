package it.francesco.bonvecchio.market.infrastructure.web;

import it.francesco.bonvecchio.market.domain.model.FetchExchangesResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketHolidaysResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketStatusResult;
import it.francesco.bonvecchio.market.domain.model.RetrieveExchanges;
import it.francesco.bonvecchio.market.domain.port.in.MarketUseCase;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/market")
@Produces(MediaType.APPLICATION_JSON)
class MarketResource {

    private final MarketUseCase marketUseCase;

    public MarketResource(MarketUseCase marketUseCase) {
        this.marketUseCase = marketUseCase;
    }

    @GET
    @Path("exchanges")
    public Response getExchanges(@QueryParam("assetClass") String assetClass, @QueryParam("locale") String locale) {
        return switch (marketUseCase.fetchExchanges(new RetrieveExchanges(assetClass, locale))) {
            case FetchExchangesResult.Success(var exchanges) -> Response.ok(exchanges).build();
            case FetchExchangesResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }

    @GET
    @Path("status")
    public Response getMarketStatus() {
        return switch (marketUseCase.fetchMarketStatus()) {
            case FetchMarketStatusResult.Success(var marketStatus) -> Response.ok(marketStatus).build();
            case FetchMarketStatusResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }

    @GET
    @Path("holidays")
    public Response getMarketHolidays() {
        return switch (marketUseCase.fetchMarketHolidays()) {
            case FetchMarketHolidaysResult.Success(var marketHolidays) -> Response.ok(marketHolidays).build();
            case FetchMarketHolidaysResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }
}
