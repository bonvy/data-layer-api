package it.francesco.bonvecchio.domain.port.in;

import it.francesco.bonvecchio.domain.model.FetchNewsResult;
import it.francesco.bonvecchio.domain.model.RetrieveNews;

public interface NewsUseCase {

    FetchNewsResult fetchNews(RetrieveNews retrieveNews);
}
