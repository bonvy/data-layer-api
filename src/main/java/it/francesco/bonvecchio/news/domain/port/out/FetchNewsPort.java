package it.francesco.bonvecchio.news.domain.port.out;

import it.francesco.bonvecchio.news.domain.model.FetchNewsResult;
import it.francesco.bonvecchio.news.domain.model.RetrieveNews;

public interface FetchNewsPort {

    FetchNewsResult fetchNews(RetrieveNews retrieveNews);
}
