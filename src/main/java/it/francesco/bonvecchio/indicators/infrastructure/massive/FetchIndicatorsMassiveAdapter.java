package it.francesco.bonvecchio.indicators.infrastructure.massive;

import it.francesco.bonvecchio.indicators.domain.model.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.domain.model.FetchMacdResult;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveIndicators;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveMacdIndicators;
import it.francesco.bonvecchio.indicators.domain.port.out.FetchIndicatorsPort;
import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveTickerIndicatorRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveIndicatorsResponseDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Function;

@ApplicationScoped
class FetchIndicatorsMassiveAdapter implements FetchIndicatorsPort {

    private final MassiveApiClient massiveApiClient;
    private final IndicatorsMassiveMapper indicatorsMassiveMapper;
    private static final Logger logger = LoggerFactory.getLogger(FetchIndicatorsMassiveAdapter.class);

    public FetchIndicatorsMassiveAdapter(@RestClient MassiveApiClient massiveApiClient, IndicatorsMassiveMapper indicatorsMassiveMapper) {
        this.massiveApiClient = massiveApiClient;
        this.indicatorsMassiveMapper = indicatorsMassiveMapper;
    }

    @Override
    public FetchIndicatorsResult fetchSmaData(RetrieveIndicators retrieveIndicators) {
        return handleIndicators(retrieveIndicators, params -> massiveApiClient.fetchSmaIndicators(retrieveIndicators.ticker(), params));
    }

    @Override
    public FetchIndicatorsResult fetchEmaData(RetrieveIndicators retrieveIndicators) {
        return handleIndicators(retrieveIndicators, params -> massiveApiClient.fetchEmaIndicators(retrieveIndicators.ticker(), params));
    }

    @Override
    public FetchIndicatorsResult fetchRsiData(RetrieveIndicators retrieveIndicators) {
        return handleIndicators(retrieveIndicators, params -> massiveApiClient.fetchRsiIndicators(retrieveIndicators.ticker(), params));
    }

    @Override
    public FetchMacdResult fetchMacdData(RetrieveMacdIndicators retrieveMacdIndicators) {
        var params = indicatorsMassiveMapper.toMassiveTickerMacdRequestParamDto(retrieveMacdIndicators);
        try {
            var response = massiveApiClient.fetchMacdIndicators(retrieveMacdIndicators.ticker(), params);
            var model = indicatorsMassiveMapper.toMacdDataReport(response);
            return new FetchMacdResult.Success(model);
        } catch (WebApplicationException e) {
            logger.error("Error while fetching indicators", e);
            return new FetchMacdResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }

    private FetchIndicatorsResult handleIndicators(RetrieveIndicators retrieveIndicators,
                                                   Function<MassiveTickerIndicatorRequestParamDto, MassiveIndicatorsResponseDto> fetch) {
        var params = indicatorsMassiveMapper.toMassiveTickerIndicatorRequestParamDto(retrieveIndicators);
        try {
            var response = fetch.apply(params);
            var model = indicatorsMassiveMapper.toDomain(response);
            return new FetchIndicatorsResult.Success(model);
        } catch (WebApplicationException e) {
            logger.error("Error while fetching indicators", e);
            return new FetchIndicatorsResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }
}
