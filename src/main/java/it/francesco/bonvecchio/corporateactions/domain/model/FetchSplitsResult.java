package it.francesco.bonvecchio.corporateactions.domain.model;

import jakarta.ws.rs.core.Response;

import java.util.List;

public sealed interface FetchSplitsResult {

    record Success(List<Split> splits) implements FetchSplitsResult {}
    record Failure(String message, Response.Status status) implements FetchSplitsResult {}
}
