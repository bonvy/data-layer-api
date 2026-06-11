package it.francesco.bonvecchio.market.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.market.domain.model.FetchExchangesResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketHolidaysResult;
import it.francesco.bonvecchio.market.domain.model.FetchMarketStatusResult;
import it.francesco.bonvecchio.market.domain.model.RetrieveExchanges;
import it.francesco.bonvecchio.market.domain.port.out.FetchMarketPort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
class FetchMarketMassiveAdapter implements FetchMarketPort {

    private final MassiveApiClient massiveApiClient;
    private final MarketMassiveMapper marketMassiveMapper;
    private static final Logger logger = LoggerFactory.getLogger(FetchMarketMassiveAdapter.class);

    public FetchMarketMassiveAdapter(@RestClient MassiveApiClient massiveApiClient, MarketMassiveMapper marketMassiveMapper) {
        this.massiveApiClient = massiveApiClient;
        this.marketMassiveMapper = marketMassiveMapper;
    }

    @Override
    public FetchExchangesResult fetchExchanges(RetrieveExchanges retrieveExchanges) {
        try {
            var responseDto = massiveApiClient.fetchExchanges(retrieveExchanges.assetClass(), retrieveExchanges.locale());
            return new FetchExchangesResult.Success(marketMassiveMapper.toExchanges(responseDto.results()));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching exchanges", e);
            return new FetchExchangesResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }

    @Override
    public FetchMarketStatusResult fetchMarketStatus() {
        try {
            var responseDto = massiveApiClient.fetchMarketStatus();
            return new FetchMarketStatusResult.Success(marketMassiveMapper.toMarketStatus(responseDto));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching market status", e);
            return new FetchMarketStatusResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }

    @Override
    public FetchMarketHolidaysResult fetchMarketHolidays() {
        try {
            var responseDtos = massiveApiClient.fetchMarketHolidays();
            return new FetchMarketHolidaysResult.Success(marketMassiveMapper.toMarketHolidays(responseDtos));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching market holidays", e);
            return new FetchMarketHolidaysResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }
}
