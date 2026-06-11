package it.francesco.bonvecchio.corporateactions.domain.model;

import jakarta.ws.rs.core.Response;

import java.util.List;

public sealed interface FetchDividendsResult {

    record Success(List<Dividend> dividends) implements FetchDividendsResult {}
    record Failure(String message, Response.Status status) implements FetchDividendsResult {}
}
