package it.francesco.bonvecchio.tickers.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickersResponseDto;
import it.francesco.bonvecchio.tickers.domain.model.FetchRelatedTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerOverviewResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerTypesResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerOverview;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerTypes;
import it.francesco.bonvecchio.tickers.domain.model.SearchTickers;
import it.francesco.bonvecchio.tickers.domain.port.out.FetchTickersPort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
class FetchTickersMassiveAdapter implements FetchTickersPort {

    private final MassiveApiClient massiveApiClient;
    private final TickersMassiveMapper tickersMassiveMapper;
    private static final Logger logger = LoggerFactory.getLogger(FetchTickersMassiveAdapter.class);

    public FetchTickersMassiveAdapter(@RestClient MassiveApiClient massiveApiClient, TickersMassiveMapper tickersMassiveMapper) {
        this.massiveApiClient = massiveApiClient;
        this.tickersMassiveMapper = tickersMassiveMapper;
    }

    @Override
    public FetchTickersResult fetchTickers(SearchTickers searchTickers) {
        try {
            MassiveTickersResponseDto responseDto = massiveApiClient.fetchTickers(tickersMassiveMapper.mapMassiveRequestParamDto(searchTickers));
            return new FetchTickersResult.Found(tickersMassiveMapper.mapTickersMassiveResponseDto(responseDto.results()));
        } catch (WebApplicationException e) {
            String body = e.getResponse().readEntity(String.class);
            logger.error("Status: {}, Body: {}", e.getResponse().getStatus(), body);
            return new FetchTickersResult.BadRequest(searchTickers);
        }
    }

    @Override
    public FetchTickerOverviewResult fetchTickerOverview(RetrieveTickerOverview retrieveTickerOverview) {
        try {
            var date = retrieveTickerOverview.date() == null ? null : retrieveTickerOverview.date().toString();
            var responseDto = massiveApiClient.fetchTickerOverview(retrieveTickerOverview.ticker(), date);
            return new FetchTickerOverviewResult.Success(tickersMassiveMapper.mapTickerOverview(responseDto.results()));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching ticker overview", e);
            return new FetchTickerOverviewResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }

    @Override
    public FetchTickerTypesResult fetchTickerTypes(RetrieveTickerTypes retrieveTickerTypes) {
        try {
            var responseDto = massiveApiClient.fetchTickerTypes(retrieveTickerTypes.assetClass(), retrieveTickerTypes.locale());
            return new FetchTickerTypesResult.Success(tickersMassiveMapper.mapTickerTypes(responseDto.results()));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching ticker types", e);
            return new FetchTickerTypesResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }

    @Override
    public FetchRelatedTickersResult fetchRelatedTickers(String ticker) {
        try {
            var responseDto = massiveApiClient.fetchRelatedCompanies(ticker);
            return new FetchRelatedTickersResult.Success(tickersMassiveMapper.mapRelatedTickers(responseDto));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching related tickers", e);
            return new FetchRelatedTickersResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }
}
