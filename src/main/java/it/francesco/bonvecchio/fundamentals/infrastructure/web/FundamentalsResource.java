package it.francesco.bonvecchio.fundamentals.infrastructure.web;

import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortInterestResult;
import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortVolumeResult;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortInterest;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortVolume;
import it.francesco.bonvecchio.fundamentals.domain.port.in.FundamentalsUseCase;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;

@Path("/fundamentals")
@Produces(MediaType.APPLICATION_JSON)
class FundamentalsResource {

    private final FundamentalsUseCase fundamentalsUseCase;

    public FundamentalsResource(FundamentalsUseCase fundamentalsUseCase) {
        this.fundamentalsUseCase = fundamentalsUseCase;
    }

    @GET
    @Path("short-interest")
    public Response getShortInterest(@QueryParam("ticker") String ticker,
                                     @QueryParam("daysToCover") Double daysToCover,
                                     @QueryParam("settlementDate") LocalDate settlementDate,
                                     @QueryParam("avgDailyVolume") Long avgDailyVolume,
                                     @QueryParam("limit") Integer limit,
                                     @QueryParam("sort") String sort) {
        var retrieveShortInterest = new RetrieveShortInterest(ticker, daysToCover, settlementDate, avgDailyVolume, limit, sort);
        return switch (fundamentalsUseCase.fetchShortInterest(retrieveShortInterest)) {
            case FetchShortInterestResult.Success(var shortInterests) -> Response.ok(shortInterests).build();
            case FetchShortInterestResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }

    @GET
    @Path("short-volume")
    public Response getShortVolume(@QueryParam("ticker") String ticker,
                                   @QueryParam("date") LocalDate date,
                                   @QueryParam("shortVolumeRatio") Double shortVolumeRatio,
                                   @QueryParam("limit") Integer limit,
                                   @QueryParam("sort") String sort) {
        var retrieveShortVolume = new RetrieveShortVolume(ticker, date, shortVolumeRatio, limit, sort);
        return switch (fundamentalsUseCase.fetchShortVolume(retrieveShortVolume)) {
            case FetchShortVolumeResult.Success(var shortVolumes) -> Response.ok(shortVolumes).build();
            case FetchShortVolumeResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }
}
