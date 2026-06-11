package it.francesco.bonvecchio.news.domain.model;

import java.time.Instant;
import java.util.List;

public record NewsArticle(
        String id,
        String title,
        String author,
        String description,
        String articleUrl,
        String ampUrl,
        String imageUrl,
        List<String> keywords,
        Instant publishedUtc,
        List<String> tickers,
        Publisher publisher,
        List<Insight> insights
) {
    public record Publisher(String name, String homepageUrl, String logoUrl, String faviconUrl) {}

    public record Insight(String ticker, String sentiment, String sentimentReasoning) {}
}
