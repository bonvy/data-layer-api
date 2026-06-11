package it.francesco.bonvecchio.indicators.domain.model;

import jakarta.ws.rs.core.Response;

public sealed interface FetchMacdResult {

    record Success(MacdDataReport macdDataReport) implements FetchMacdResult {}
    record Failure(String message, Response.Status status) implements FetchMacdResult {}
}
