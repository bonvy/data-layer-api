package it.francesco.bonvecchio.indicators.infrastructure.web;

import it.francesco.bonvecchio.indicators.domain.model.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.domain.model.FetchMacdResult;
import it.francesco.bonvecchio.indicators.domain.port.in.IndicatorsUseCase;
import it.francesco.bonvecchio.indicators.infrastructure.web.dto.RetrieveIndicatorsQueryDto;
import it.francesco.bonvecchio.indicators.infrastructure.web.dto.RetrieveMacdQueryDto;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.function.Function;

@Path("/indicators/fetch")
@Produces(MediaType.APPLICATION_JSON)
class IndicatorsResource {

    private final IndicatorsUseCase indicatorsUseCase;
    private final IndicatorsWebMapper indicatorsWebMapper;

    private final Function<FetchIndicatorsResult, Response> handleFetchIndicatorsResult;
    private final Function<FetchMacdResult, Response> handleFetchMacdResult;

    public IndicatorsResource(IndicatorsUseCase indicatorsUseCase, IndicatorsWebMapper indicatorsWebMapper) {
        this.indicatorsUseCase = indicatorsUseCase;
        this.indicatorsWebMapper = indicatorsWebMapper;

        handleFetchIndicatorsResult = (result) -> switch (result) {
            case FetchIndicatorsResult.Success(var data) -> Response.ok(data).build();
            case FetchIndicatorsResult.Failure(var message, var status) -> Response.status(status).build();
        };

        handleFetchMacdResult = (result) -> switch (result) {
            case FetchMacdResult.Success(var data) -> Response.ok(data).build();
            case FetchMacdResult.Failure(var message, var status) -> Response.status(status).build();
        };
    }

    @GET
    @Path("sma/{ticker}")
    public Response getSmaData(@PathParam("ticker") String ticker, @BeanParam @Valid RetrieveIndicatorsQueryDto dto) {
        var retrieveIndicators = indicatorsWebMapper.toRetrieveIndicatorsFromDto(ticker, dto);
        return handleFetchIndicatorsResult.apply(indicatorsUseCase.fetchSmaData(retrieveIndicators));
    }

    @GET
    @Path("ema/{ticker}")
    public Response getEmaData(@PathParam("ticker") String ticker, @BeanParam @Valid RetrieveIndicatorsQueryDto dto) {
        var retrieveIndicators = indicatorsWebMapper.toRetrieveIndicatorsFromDto(ticker, dto);
        return handleFetchIndicatorsResult.apply(indicatorsUseCase.fetchEmaData(retrieveIndicators));
    }

    @GET
    @Path("rsi/{ticker}")
    public Response getRsiData(@PathParam("ticker") String ticker, @BeanParam @Valid RetrieveIndicatorsQueryDto dto) {
        var retrieveIndicators = indicatorsWebMapper.toRetrieveIndicatorsFromDto(ticker, dto);
        return handleFetchIndicatorsResult.apply(indicatorsUseCase.fetchRsiData(retrieveIndicators));
    }

    @GET
    @Path("macd/{ticker}")
    public Response getMacdData(@PathParam("ticker") String ticker, @BeanParam @Valid RetrieveMacdQueryDto dto) {
        var retrieveMacdIndicators = indicatorsWebMapper.toRetrieveMacdIndicatorsFromDto(ticker, dto);
        return handleFetchMacdResult.apply(indicatorsUseCase.fetchMacdData(retrieveMacdIndicators));
    }
}
