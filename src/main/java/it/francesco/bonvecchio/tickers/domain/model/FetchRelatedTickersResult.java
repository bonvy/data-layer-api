package it.francesco.bonvecchio.tickers.domain.model;

import jakarta.ws.rs.core.Response;

public sealed interface FetchRelatedTickersResult {

    record Success(RelatedTickers relatedTickers) implements FetchRelatedTickersResult {}
    record Failure(String message, Response.Status status) implements FetchRelatedTickersResult {}
}
