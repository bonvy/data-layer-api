package it.francesco.bonvecchio.indicators;

import it.francesco.bonvecchio.indicators.mappers.SmaMapper;
import it.francesco.bonvecchio.indicators.models.domain.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.models.dto.RetrieveIndicatorsQueryDto;
import it.francesco.bonvecchio.indicators.services.IndicatorsService;
import jakarta.validation.Valid;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/indicators/fetch")
@Produces(MediaType.APPLICATION_JSON)
class IndicatorsResource {

    private final IndicatorsService indicatorsService;
    private final SmaMapper smaMapper;
    public IndicatorsResource(IndicatorsService indicatorsService, SmaMapper smaMapper) {
        this.indicatorsService = indicatorsService;
        this.smaMapper = smaMapper;
    }

    @GET
    @Path("sma/{ticker}")
    public Response getSmaData(@PathParam("ticker") String ticker, @BeanParam @Valid RetrieveIndicatorsQueryDto dto) {
        var retriveInd = smaMapper.toRetriveIndicatorsFromDto(ticker, dto);
        return switch (this.indicatorsService.fetchIndicators(retriveInd)){
            case FetchIndicatorsResult.Success(var data) -> Response.ok(data).build();
            case FetchIndicatorsResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }

    @GET
    @Path("ema/{ticker}")
    public Response getEmaData(@PathParam("ticker") String ticker, @BeanParam @Valid RetrieveIndicatorsQueryDto dto){
        return Response.status(Response.Status.NOT_IMPLEMENTED).build();
    }

}
