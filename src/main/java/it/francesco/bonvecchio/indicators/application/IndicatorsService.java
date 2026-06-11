package it.francesco.bonvecchio.indicators.application;

import it.francesco.bonvecchio.indicators.domain.model.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.domain.model.FetchMacdResult;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveIndicators;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveMacdIndicators;
import it.francesco.bonvecchio.indicators.domain.port.in.IndicatorsUseCase;
import it.francesco.bonvecchio.indicators.domain.port.out.FetchIndicatorsPort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
class IndicatorsService implements IndicatorsUseCase {

    private final FetchIndicatorsPort fetchIndicatorsPort;

    public IndicatorsService(FetchIndicatorsPort fetchIndicatorsPort) {
        this.fetchIndicatorsPort = fetchIndicatorsPort;
    }

    @Override
    public FetchIndicatorsResult fetchSmaData(RetrieveIndicators retrieveIndicators) {
        return fetchIndicatorsPort.fetchSmaData(retrieveIndicators);
    }

    @Override
    public FetchIndicatorsResult fetchEmaData(RetrieveIndicators retrieveIndicators) {
        return fetchIndicatorsPort.fetchEmaData(retrieveIndicators);
    }

    @Override
    public FetchIndicatorsResult fetchRsiData(RetrieveIndicators retrieveIndicators) {
        return fetchIndicatorsPort.fetchRsiData(retrieveIndicators);
    }

    @Override
    public FetchMacdResult fetchMacdData(RetrieveMacdIndicators retrieveMacdIndicators) {
        return fetchIndicatorsPort.fetchMacdData(retrieveMacdIndicators);
    }
}
