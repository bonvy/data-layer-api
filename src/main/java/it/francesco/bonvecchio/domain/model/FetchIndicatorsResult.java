package it.francesco.bonvecchio.domain.model;

import jakarta.ws.rs.core.Response;

public sealed interface FetchIndicatorsResult {

    record Success(DataReport dataReport) implements FetchIndicatorsResult {}
    record Failure(String message, Response.Status status) implements FetchIndicatorsResult {}
}
