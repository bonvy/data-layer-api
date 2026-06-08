package it.francesco.bonvecchio.indicators.services;

import it.francesco.bonvecchio.indicators.models.domain.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.models.domain.RetriveIndicators;

public interface IndicatorsService {

    FetchIndicatorsResult fetchSmaData(RetriveIndicators retriveIndicators);

    FetchIndicatorsResult fetchEmaData(RetriveIndicators retriveIndicators);
}
