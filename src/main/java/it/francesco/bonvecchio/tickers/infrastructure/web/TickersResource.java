package it.francesco.bonvecchio.tickers.infrastructure.web;

import it.francesco.bonvecchio.tickers.domain.model.FetchTickersResult;
import it.francesco.bonvecchio.tickers.domain.port.in.TickersUseCase;
import it.francesco.bonvecchio.tickers.infrastructure.web.dto.TickerQueryParamDto;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/tickers/search")
@Produces(MediaType.APPLICATION_JSON)
class TickersResource {

    private final TickersUseCase tickersUseCase;
    private final TickersWebMapper tickersWebMapper;

    public TickersResource(TickersUseCase tickersUseCase, TickersWebMapper tickersWebMapper) {
        this.tickersUseCase = tickersUseCase;
        this.tickersWebMapper = tickersWebMapper;
    }

    @GET
    public Response retrieveTickers(@BeanParam @Valid TickerQueryParamDto tickerQueryParamDto) {
        var searchTicker = tickersWebMapper.mapTickersQueryParamDto(tickerQueryParamDto);
        return switch (tickersUseCase.fetchTickers(searchTicker)) {
            case FetchTickersResult.Found(var tickers) -> Response.ok(tickersWebMapper.mapRetrievedTickersDto(tickers)).build();
            case FetchTickersResult.BadRequest(var searchTickers) -> Response.status(Response.Status.BAD_REQUEST).build();
        };
    }
}
