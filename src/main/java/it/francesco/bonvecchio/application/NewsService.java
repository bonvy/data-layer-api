package it.francesco.bonvecchio.application;

import it.francesco.bonvecchio.domain.model.FetchNewsResult;
import it.francesco.bonvecchio.domain.model.RetrieveNews;
import it.francesco.bonvecchio.domain.port.in.NewsUseCase;
import it.francesco.bonvecchio.domain.port.out.FetchNewsPort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
class NewsService implements NewsUseCase {

    private final FetchNewsPort fetchNewsPort;

    public NewsService(FetchNewsPort fetchNewsPort) {
        this.fetchNewsPort = fetchNewsPort;
    }

    @Override
    public FetchNewsResult fetchNews(RetrieveNews retrieveNews) {
        return fetchNewsPort.fetchNews(retrieveNews);
    }
}
