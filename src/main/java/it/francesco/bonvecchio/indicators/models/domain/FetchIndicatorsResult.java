package it.francesco.bonvecchio.indicators.models.domain;

import jakarta.ws.rs.core.Response;

public sealed interface FetchIndicatorsResult {

    record Success(SmaReport smaReport) implements FetchIndicatorsResult {}
    record Failure(String message, Response.Status status) implements FetchIndicatorsResult {}
}
