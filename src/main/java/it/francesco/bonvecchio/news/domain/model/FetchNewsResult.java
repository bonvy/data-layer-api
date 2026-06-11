package it.francesco.bonvecchio.news.domain.model;

import jakarta.ws.rs.core.Response;

import java.util.List;

public sealed interface FetchNewsResult {

    record Success(List<NewsArticle> articles) implements FetchNewsResult {}
    record Failure(String message, Response.Status status) implements FetchNewsResult {}
}
