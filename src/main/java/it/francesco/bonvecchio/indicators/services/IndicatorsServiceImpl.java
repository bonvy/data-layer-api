package it.francesco.bonvecchio.indicators.services;

import it.francesco.bonvecchio.indicators.models.domain.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.models.domain.RetriveIndicators;
import it.francesco.bonvecchio.indicators.ports.FetchIndicatorsPort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
class IndicatorsServiceImpl implements IndicatorsService{

    private final FetchIndicatorsPort fetchIndicatorsPort;

    public IndicatorsServiceImpl(FetchIndicatorsPort fetchIndicatorsPort) {
        this.fetchIndicatorsPort = fetchIndicatorsPort;
    }

    @Override
    public FetchIndicatorsResult fetchIndicators(RetriveIndicators retriveIndicators) {
        return this.fetchIndicatorsPort.fetchIndicators(retriveIndicators);
    }
}
