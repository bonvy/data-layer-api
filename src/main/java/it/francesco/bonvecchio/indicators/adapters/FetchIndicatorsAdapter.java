package it.francesco.bonvecchio.indicators.adapters;

import it.francesco.bonvecchio.api.client.com.massive.MassiveApiClient;
import it.francesco.bonvecchio.indicators.mappers.IndicatorsMapper;
import it.francesco.bonvecchio.indicators.models.domain.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.models.domain.RetriveIndicators;
import it.francesco.bonvecchio.indicators.ports.FetchIndicatorsPort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
class FetchIndicatorsAdapter implements FetchIndicatorsPort {

    private final MassiveApiClient massiveApiClient;
    private final IndicatorsMapper indicatorsMapper;
    private final Logger logger = LoggerFactory.getLogger(FetchIndicatorsAdapter.class);
    public FetchIndicatorsAdapter(@RestClient MassiveApiClient massiveApiClient, IndicatorsMapper indicatorsMapper) {
        this.massiveApiClient = massiveApiClient;
        this.indicatorsMapper = indicatorsMapper;
    }

    @Override
    public FetchIndicatorsResult fetchSmaData(RetriveIndicators retriveIndicators) {
        return handleIndicators(retriveIndicators, (params)->massiveApiClient.fetchSmaIndicators(retriveIndicators.ticker(), params));
    }

    @Override
    public FetchIndicatorsResult fetchEmaData(RetriveIndicators retriveIndicators) {
        return handleIndicators(retriveIndicators, (params)->massiveApiClient.fetchEmaIndicators(retriveIndicators.ticker(), params));
    }


        private FetchIndicatorsResult handleIndicators(RetriveIndicators retriveIndicators, RetrieveIndicators retrieveIndicators) {
        var params = indicatorsMapper.toMassiveTickerIndicatorRequestParamDto(retriveIndicators);
            try{
                var response = retrieveIndicators.retrieveIndicators(params);
                var model = indicatorsMapper.toDomain(response);
                return new FetchIndicatorsResult.Success(model);
            } catch (WebApplicationException e) {
                logger.error("Error while fetching indicators", e);
                return new FetchIndicatorsResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
            }
    }
}
