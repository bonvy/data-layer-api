package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record MassiveNewsResponseDto(
        Integer count,
        @JsonProperty("next_url") String nextUrl,
        @JsonProperty("request_id") String requestId,
        List<ArticleDto> results,
        String status
) {
    public record ArticleDto(
            String id,
            String title,
            String author,
            String description,
            @JsonProperty("article_url") String articleUrl,
            @JsonProperty("amp_url") String ampUrl,
            @JsonProperty("image_url") String imageUrl,
            List<String> keywords,
            @JsonProperty("published_utc") String publishedUtc,
            List<String> tickers,
            PublisherDto publisher,
            List<InsightDto> insights
    ) {}

    public record PublisherDto(
            String name,
            @JsonProperty("homepage_url") String homepageUrl,
            @JsonProperty("logo_url") String logoUrl,
            @JsonProperty("favicon_url") String faviconUrl
    ) {}

    public record InsightDto(
            String ticker,
            String sentiment,
            @JsonProperty("sentiment_reasoning") String sentimentReasoning
    ) {}
}
