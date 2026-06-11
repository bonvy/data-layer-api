package it.francesco.bonvecchio.news.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.news.domain.model.FetchNewsResult;
import it.francesco.bonvecchio.news.domain.model.RetrieveNews;
import it.francesco.bonvecchio.news.domain.port.out.FetchNewsPort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
class FetchNewsMassiveAdapter implements FetchNewsPort {

    private final MassiveApiClient massiveApiClient;
    private final NewsMassiveMapper newsMassiveMapper;
    private static final Logger logger = LoggerFactory.getLogger(FetchNewsMassiveAdapter.class);

    public FetchNewsMassiveAdapter(@RestClient MassiveApiClient massiveApiClient, NewsMassiveMapper newsMassiveMapper) {
        this.massiveApiClient = massiveApiClient;
        this.newsMassiveMapper = newsMassiveMapper;
    }

    @Override
    public FetchNewsResult fetchNews(RetrieveNews retrieveNews) {
        try {
            var params = newsMassiveMapper.toMassiveNewsRequestParamDto(retrieveNews);
            var responseDto = massiveApiClient.fetchNews(params);
            return new FetchNewsResult.Success(newsMassiveMapper.toNewsArticles(responseDto.results()));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching news", e);
            return new FetchNewsResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }
}
