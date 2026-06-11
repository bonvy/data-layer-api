package it.francesco.bonvecchio.news.domain.port.in;

import it.francesco.bonvecchio.news.domain.model.FetchNewsResult;
import it.francesco.bonvecchio.news.domain.model.RetrieveNews;

public interface NewsUseCase {

    FetchNewsResult fetchNews(RetrieveNews retrieveNews);
}
