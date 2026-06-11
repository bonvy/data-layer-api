package it.francesco.bonvecchio.news.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveNewsResponseDto;
import it.francesco.bonvecchio.news.domain.model.RetrieveNews;
import it.francesco.bonvecchio.shared.domain.Order;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class NewsMassiveMapperTest {

    private final NewsMassiveMapper mapper = new NewsMassiveMapperImpl();

    @Test
    void to_news_articles_maps_nested_publisher_and_insights() {
        var publisherDto = new MassiveNewsResponseDto.PublisherDto("Reuters", "https://www.reuters.com",
                "https://www.reuters.com/logo.png", "https://www.reuters.com/favicon.ico");
        var insightDto = new MassiveNewsResponseDto.InsightDto("AAPL", "positive", "Strong earnings.");
        var articleDto = new MassiveNewsResponseDto.ArticleDto("news-1", "Apple beats estimates", "Jane Doe",
                "Apple reported strong quarterly results.", "https://example.com/article",
                "https://example.com/article/amp", "https://example.com/image.jpg",
                List.of("earnings", "tech"), "2026-06-01T13:30:00Z", List.of("AAPL"),
                publisherDto, List.of(insightDto));

        var articles = mapper.toNewsArticles(List.of(articleDto));

        assertThat(articles).hasSize(1);
        var article = articles.getFirst();
        assertThat(article.id()).isEqualTo("news-1");
        assertThat(article.title()).isEqualTo("Apple beats estimates");
        assertThat(article.author()).isEqualTo("Jane Doe");
        assertThat(article.description()).isEqualTo("Apple reported strong quarterly results.");
        assertThat(article.articleUrl()).isEqualTo("https://example.com/article");
        assertThat(article.ampUrl()).isEqualTo("https://example.com/article/amp");
        assertThat(article.imageUrl()).isEqualTo("https://example.com/image.jpg");
        assertThat(article.keywords()).containsExactly("earnings", "tech");
        assertThat(article.publishedUtc()).isEqualTo(Instant.parse("2026-06-01T13:30:00Z"));
        assertThat(article.tickers()).containsExactly("AAPL");
        assertThat(article.publisher().name()).isEqualTo("Reuters");
        assertThat(article.publisher().homepageUrl()).isEqualTo("https://www.reuters.com");
        assertThat(article.insights()).hasSize(1);
        assertThat(article.insights().getFirst().sentiment()).isEqualTo("positive");
        assertThat(article.insights().getFirst().sentimentReasoning()).isEqualTo("Strong earnings.");
    }

    @Test
    void to_massive_news_request_param_dto_maps_query_fields() {
        var retrieveNews = new RetrieveNews("AAPL", LocalDate.of(2026, 6, 1), Order.DESC, 10, "published_utc");

        var dto = mapper.toMassiveNewsRequestParamDto(retrieveNews);

        assertThat(dto.getTicker()).isEqualTo("AAPL");
        assertThat(dto.getPublishedUtc()).isEqualTo("2026-06-01");
        assertThat(dto.getOrder()).isEqualTo(Order.DESC);
        assertThat(dto.getLimit()).isEqualTo(10);
        assertThat(dto.getSort()).isEqualTo("published_utc");
    }

    @Test
    void map_instant_parses_rfc3339_and_handles_null() {
        assertThat(mapper.mapInstant("2026-06-01T13:30:00Z")).isEqualTo(Instant.parse("2026-06-01T13:30:00Z"));
        assertThat(mapper.mapInstant(null)).isNull();
    }
}
