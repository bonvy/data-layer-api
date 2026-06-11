package it.francesco.bonvecchio.domain.model;

import jakarta.ws.rs.core.Response;

import java.util.List;

public sealed interface FetchMarketHolidaysResult {

    record Success(List<MarketHoliday> marketHolidays) implements FetchMarketHolidaysResult {}
    record Failure(String message, Response.Status status) implements FetchMarketHolidaysResult {}
}
