package it.francesco.bonvecchio.news.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveNewsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveNewsResponseDto;
import it.francesco.bonvecchio.news.domain.model.FetchNewsResult;
import it.francesco.bonvecchio.news.domain.model.RetrieveNews;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FetchNewsMassiveAdapterTest {

    @Mock
    MassiveApiClient massiveApiClient;

    FetchNewsMassiveAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new FetchNewsMassiveAdapter(massiveApiClient, new NewsMassiveMapperImpl());
    }

    @Test
    void fetch_news_returns_success_on_valid_response() {
        var articleDto = new MassiveNewsResponseDto.ArticleDto("news-1", "Apple beats estimates", "Jane Doe",
                "Apple reported strong quarterly results.", "https://example.com/article", null, null,
                List.of("earnings"), "2026-06-01T13:30:00Z", List.of("AAPL"),
                new MassiveNewsResponseDto.PublisherDto("Reuters", "https://www.reuters.com", null, null),
                List.of(new MassiveNewsResponseDto.InsightDto("AAPL", "positive", "Strong earnings.")));
        var response = new MassiveNewsResponseDto(1, null, "req-1", List.of(articleDto), "OK");
        when(massiveApiClient.fetchNews(any(MassiveNewsRequestParamDto.class))).thenReturn(response);

        var result = adapter.fetchNews(new RetrieveNews("AAPL", null, null, null, null));

        assertThat(result).isInstanceOf(FetchNewsResult.Success.class);
        var success = (FetchNewsResult.Success) result;
        assertThat(success.articles()).hasSize(1);
        assertThat(success.articles().getFirst().publishedUtc()).isEqualTo(Instant.parse("2026-06-01T13:30:00Z"));
        assertThat(success.articles().getFirst().publisher().name()).isEqualTo("Reuters");
        verify(massiveApiClient).fetchNews(any(MassiveNewsRequestParamDto.class));
    }

    @Test
    void fetch_news_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.FORBIDDEN);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchNews(any(MassiveNewsRequestParamDto.class))).thenThrow(exception);

        var result = adapter.fetchNews(new RetrieveNews("AAPL", null, null, null, null));

        assertThat(result).isInstanceOf(FetchNewsResult.Failure.class);
        assertThat(((FetchNewsResult.Failure) result).status()).isEqualTo(Response.Status.FORBIDDEN);
    }
}
