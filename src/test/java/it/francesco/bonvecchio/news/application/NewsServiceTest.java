package it.francesco.bonvecchio.news.application;

import it.francesco.bonvecchio.news.domain.model.FetchNewsResult;
import it.francesco.bonvecchio.news.domain.model.RetrieveNews;
import it.francesco.bonvecchio.news.domain.port.out.FetchNewsPort;
import it.francesco.bonvecchio.shared.domain.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NewsServiceTest {

    @Mock
    FetchNewsPort fetchNewsPort;

    NewsService newsService;

    @BeforeEach
    void setUp() {
        newsService = new NewsService(fetchNewsPort);
    }

    @Test
    void fetch_news_delegates_to_port() {
        var retrieveNews = new RetrieveNews("AAPL", LocalDate.of(2026, 6, 1), Order.DESC, 10, "published_utc");
        var expected = new FetchNewsResult.Success(List.of());
        when(fetchNewsPort.fetchNews(retrieveNews)).thenReturn(expected);

        var result = newsService.fetchNews(retrieveNews);

        assertThat(result).isSameAs(expected);
        verify(fetchNewsPort).fetchNews(retrieveNews);
    }
}
