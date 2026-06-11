package it.francesco.bonvecchio.market.domain.model;

import jakarta.ws.rs.core.Response;

public sealed interface FetchMarketStatusResult {

    record Success(MarketStatus marketStatus) implements FetchMarketStatusResult {}
    record Failure(String message, Response.Status status) implements FetchMarketStatusResult {}
}
