package it.francesco.bonvecchio.tickers.domain.model;

import jakarta.ws.rs.core.Response;

import java.util.List;

public sealed interface FetchTickerTypesResult {

    record Success(List<TickerType> tickerTypes) implements FetchTickerTypesResult {}
    record Failure(String message, Response.Status status) implements FetchTickerTypesResult {}
}
