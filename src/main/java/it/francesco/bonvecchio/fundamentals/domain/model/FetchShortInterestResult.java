package it.francesco.bonvecchio.fundamentals.domain.model;

import jakarta.ws.rs.core.Response;

import java.util.List;

public sealed interface FetchShortInterestResult {

    record Success(List<ShortInterest> shortInterests) implements FetchShortInterestResult {}
    record Failure(String message, Response.Status status) implements FetchShortInterestResult {}
}
