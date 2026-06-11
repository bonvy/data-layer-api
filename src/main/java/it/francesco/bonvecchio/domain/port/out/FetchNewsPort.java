package it.francesco.bonvecchio.domain.port.out;

import it.francesco.bonvecchio.domain.model.FetchNewsResult;
import it.francesco.bonvecchio.domain.model.RetrieveNews;

public interface FetchNewsPort {

    FetchNewsResult fetchNews(RetrieveNews retrieveNews);
}
