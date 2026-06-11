package it.francesco.bonvecchio.news.infrastructure.web;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import it.francesco.bonvecchio.news.domain.model.FetchNewsResult;
import it.francesco.bonvecchio.news.domain.model.NewsArticle;
import it.francesco.bonvecchio.news.domain.model.RetrieveNews;
import it.francesco.bonvecchio.news.domain.port.in.NewsUseCase;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@QuarkusTest
class NewsResourceTest {

    @InjectMock
    NewsUseCase newsUseCase;

    @Test
    void get_news_returns_200_on_success() {
        var article = new NewsArticle("news-1", "Apple beats estimates", "Jane Doe",
                "Apple reported strong quarterly results.", "https://example.com/article", null, null,
                List.of("earnings"), Instant.parse("2026-06-01T13:30:00Z"), List.of("AAPL"),
                new NewsArticle.Publisher("Reuters", "https://www.reuters.com", null, null),
                List.of(new NewsArticle.Insight("AAPL", "positive", "Strong earnings.")));
        when(newsUseCase.fetchNews(any(RetrieveNews.class)))
                .thenReturn(new FetchNewsResult.Success(List.of(article)));

        given()
                .when().get("/news?ticker=AAPL&order=desc&limit=10")
                .then()
                .statusCode(200)
                .body("[0].title", is("Apple beats estimates"))
                .body("[0].publisher.name", is("Reuters"))
                .body("[0].insights[0].sentiment", is("positive"));
    }

    @Test
    void get_news_returns_failure_status() {
        when(newsUseCase.fetchNews(any(RetrieveNews.class)))
                .thenReturn(new FetchNewsResult.Failure("forbidden", Response.Status.FORBIDDEN));

        given()
                .when().get("/news")
                .then()
                .statusCode(403);
    }
}
