package it.francesco.bonvecchio.domain.model;

import jakarta.ws.rs.core.Response;

import java.util.List;

public sealed interface FetchExchangesResult {

    record Success(List<Exchange> exchanges) implements FetchExchangesResult {}
    record Failure(String message, Response.Status status) implements FetchExchangesResult {}
}
