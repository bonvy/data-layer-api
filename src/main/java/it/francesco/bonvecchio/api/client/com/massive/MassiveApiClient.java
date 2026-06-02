package it.francesco.bonvecchio.api.client.com.massive;


import it.francesco.bonvecchio.api.client.com.massive.models.dto.request.MassiveSearchTickersRequestParamDto;
import it.francesco.bonvecchio.api.client.com.massive.models.dto.request.MassiveTickerIndicatorRequestParamDto;
import it.francesco.bonvecchio.api.client.com.massive.models.dto.response.MassiveSmaResponseResponseDto;
import it.francesco.bonvecchio.api.client.com.massive.models.dto.response.MassiveTickersResponseDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;


@RegisterRestClient(configKey = "massive-api")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface MassiveApiClient {

    @GET
    @Path("/reference/tickers")
    MassiveTickersResponseDto fetchTickers(@BeanParam  MassiveSearchTickersRequestParamDto massiveSearchTickersRequestParamDto);

    @GET
    @Path("/v1/indicators/sma/ticker")
    MassiveSmaResponseResponseDto fetchTickerIndicator(@BeanParam MassiveTickerIndicatorRequestParamDto massiveTickerIndicatorRequestParamDto);
}
