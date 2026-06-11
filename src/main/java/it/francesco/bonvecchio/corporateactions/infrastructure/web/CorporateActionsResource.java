package it.francesco.bonvecchio.corporateactions.infrastructure.web;

import it.francesco.bonvecchio.corporateactions.domain.model.FetchDividendsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.FetchSplitsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveDividends;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveSplits;
import it.francesco.bonvecchio.corporateactions.domain.port.in.CorporateActionsUseCase;
import it.francesco.bonvecchio.shared.domain.AdjustmentType;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;

@Path("/corporate-actions")
@Produces(MediaType.APPLICATION_JSON)
class CorporateActionsResource {

    private final CorporateActionsUseCase corporateActionsUseCase;

    public CorporateActionsResource(CorporateActionsUseCase corporateActionsUseCase) {
        this.corporateActionsUseCase = corporateActionsUseCase;
    }

    @GET
    @Path("splits")
    public Response getSplits(@QueryParam("ticker") String ticker,
                              @QueryParam("executionDate") LocalDate executionDate,
                              @QueryParam("adjustmentType") AdjustmentType adjustmentType,
                              @QueryParam("limit") Integer limit,
                              @QueryParam("sort") String sort) {
        var retrieveSplits = new RetrieveSplits(ticker, executionDate, adjustmentType, limit, sort);
        return switch (corporateActionsUseCase.fetchSplits(retrieveSplits)) {
            case FetchSplitsResult.Success(var splits) -> Response.ok(splits).build();
            case FetchSplitsResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }

    @GET
    @Path("dividends")
    public Response getDividends(@QueryParam("ticker") String ticker,
                                 @QueryParam("exDividendDate") LocalDate exDividendDate,
                                 @QueryParam("frequency") Integer frequency,
                                 @QueryParam("distributionType") String distributionType,
                                 @QueryParam("limit") Integer limit,
                                 @QueryParam("sort") String sort) {
        var retrieveDividends = new RetrieveDividends(ticker, exDividendDate, frequency, distributionType, limit, sort);
        return switch (corporateActionsUseCase.fetchDividends(retrieveDividends)) {
            case FetchDividendsResult.Success(var dividends) -> Response.ok(dividends).build();
            case FetchDividendsResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }
}
