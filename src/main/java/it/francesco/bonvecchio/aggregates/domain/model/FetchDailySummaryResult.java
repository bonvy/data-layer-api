package it.francesco.bonvecchio.aggregates.domain.model;

import jakarta.ws.rs.core.Response;

public sealed interface FetchDailySummaryResult {

    record Success(DailySummary dailySummary) implements FetchDailySummaryResult {}
    record Failure(String message, Response.Status status) implements FetchDailySummaryResult {}
}
