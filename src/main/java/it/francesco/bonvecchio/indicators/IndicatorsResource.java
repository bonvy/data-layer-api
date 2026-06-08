package it.francesco.bonvecchio.indicators;

import it.francesco.bonvecchio.indicators.mappers.IndicatorsMapper;
import it.francesco.bonvecchio.indicators.models.domain.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.models.domain.RetriveIndicators;
import it.francesco.bonvecchio.indicators.models.dto.RetrieveIndicatorsQueryDto;
import it.francesco.bonvecchio.indicators.services.IndicatorsService;
import jakarta.validation.Valid;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.function.Function;

@Path("/indicators/fetch")
@Produces(MediaType.APPLICATION_JSON)
class IndicatorsResource {

    private final IndicatorsService indicatorsService;
    private final IndicatorsMapper indicatorsMapper;

    private final Function<FetchIndicatorsResult, Response> handleFetchIndicatorsResult;

    public IndicatorsResource(IndicatorsService indicatorsService, IndicatorsMapper indicatorsMapper) {
        this.indicatorsService = indicatorsService;
        this.indicatorsMapper = indicatorsMapper;

        handleFetchIndicatorsResult = (result) -> switch (result) {
            case FetchIndicatorsResult.Success(var data) -> Response.ok(data).build();
            case FetchIndicatorsResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }

    @GET
    @Path("sma/{ticker}")
    public Response getSmaData(@PathParam("ticker") String ticker, @BeanParam @Valid RetrieveIndicatorsQueryDto dto) {
        var retriveInd = indicatorsMapper.toRetriveIndicatorsFromDto(ticker, dto);
        return  handleFetchIndicatorsResult.apply(this.indicatorsService.fetchSmaData(retriveInd));
    }

    @GET
    @Path("ema/{ticker}")
    public Response getEmaData(@PathParam("ticker") String ticker, @BeanParam @Valid RetrieveIndicatorsQueryDto dto){
        var retriveInd = indicatorsMapper.toRetriveIndicatorsFromDto(ticker, dto);
        return  handleFetchIndicatorsResult.apply(this.indicatorsService.fetchEmaData(retriveInd));

    }

}
