package it.francesco.bonvecchio.api.client.com.massive;


import it.francesco.bonvecchio.api.client.com.massive.models.dto.request.MassiveSearchTickersRequestParamDto;
import it.francesco.bonvecchio.api.client.com.massive.models.dto.request.MassiveTickerIndicatorRequestParamDto;
import it.francesco.bonvecchio.api.client.com.massive.models.dto.response.MassiveIndicatorsResponseResponseDto;
import it.francesco.bonvecchio.api.client.com.massive.models.dto.response.MassiveTickersResponseDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.jspecify.annotations.NonNull;


@RegisterRestClient(configKey = "massive-api")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface MassiveApiClient {

    @GET
    @Path("/v3/reference/tickers")
    MassiveTickersResponseDto fetchTickers(@BeanParam  MassiveSearchTickersRequestParamDto massiveSearchTickersRequestParamDto);

    @GET
    @Path("/v1/indicators/sma/{ticker}")
    MassiveIndicatorsResponseResponseDto fetchSmaIndicators(@PathParam("ticker") @NonNull String ticker, @BeanParam MassiveTickerIndicatorRequestParamDto massiveTickerIndicatorRequestParamDto);

    @GET
    @Path("/v1/indicators/ema/{ticker}")
    MassiveIndicatorsResponseResponseDto fetchEmaIndicators(@PathParam("ticker") @NonNull String ticker, @BeanParam MassiveTickerIndicatorRequestParamDto massiveTickerIndicatorRequestParamDto);

}
