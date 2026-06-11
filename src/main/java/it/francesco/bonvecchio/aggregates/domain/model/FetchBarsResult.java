package it.francesco.bonvecchio.aggregates.domain.model;

import jakarta.ws.rs.core.Response;

public sealed interface FetchBarsResult {

    record Success(BarsReport barsReport) implements FetchBarsResult {}
    record Failure(String message, Response.Status status) implements FetchBarsResult {}
}
