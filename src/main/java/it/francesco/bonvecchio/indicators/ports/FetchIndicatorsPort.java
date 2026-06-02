package it.francesco.bonvecchio.indicators.ports;

import it.francesco.bonvecchio.indicators.models.domain.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.models.domain.RetriveIndicators;

public interface FetchIndicatorsPort {

    FetchIndicatorsResult fetchIndicators(RetriveIndicators retriveIndicators);
}
