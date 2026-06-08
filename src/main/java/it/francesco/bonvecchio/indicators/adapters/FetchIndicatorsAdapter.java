package it.francesco.bonvecchio.indicators.adapters;

import it.francesco.bonvecchio.api.client.com.massive.MassiveApiClient;
import it.francesco.bonvecchio.indicators.mappers.SmaMapper;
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
    private final SmaMapper smaMapper;
    private final Logger logger = LoggerFactory.getLogger(FetchIndicatorsAdapter.class);
    public FetchIndicatorsAdapter(@RestClient MassiveApiClient massiveApiClient, SmaMapper smaMapper) {
        this.massiveApiClient = massiveApiClient;
        this.smaMapper = smaMapper;
    }

    @Override
    public FetchIndicatorsResult fetchIndicators(RetriveIndicators retriveIndicators) {

        var dto = smaMapper.toMassiveTickerIndicatorRequestParamDto(retriveIndicators);
        try{
            var response = this.massiveApiClient.fetchTickerIndicator(retriveIndicators.ticker(), dto);
            var model = smaMapper.toDomain(response);
            return new FetchIndicatorsResult.Success(model);
        } catch (WebApplicationException e) {
            logger.error("Error while fetching indicators", e);
            return new FetchIndicatorsResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }

    }
}
