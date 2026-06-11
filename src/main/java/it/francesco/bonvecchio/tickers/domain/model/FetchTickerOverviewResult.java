package it.francesco.bonvecchio.tickers.domain.model;

import jakarta.ws.rs.core.Response;

public sealed interface FetchTickerOverviewResult {

    record Success(TickerOverview tickerOverview) implements FetchTickerOverviewResult {}
    record Failure(String message, Response.Status status) implements FetchTickerOverviewResult {}
}
