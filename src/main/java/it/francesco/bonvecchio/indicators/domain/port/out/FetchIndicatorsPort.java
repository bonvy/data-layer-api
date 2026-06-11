package it.francesco.bonvecchio.indicators.domain.port.out;

import it.francesco.bonvecchio.indicators.domain.model.FetchIndicatorsResult;
import it.francesco.bonvecchio.indicators.domain.model.FetchMacdResult;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveIndicators;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveMacdIndicators;

public interface FetchIndicatorsPort {

    FetchIndicatorsResult fetchSmaData(RetrieveIndicators retrieveIndicators);

    FetchIndicatorsResult fetchEmaData(RetrieveIndicators retrieveIndicators);

    FetchIndicatorsResult fetchRsiData(RetrieveIndicators retrieveIndicators);

    FetchMacdResult fetchMacdData(RetrieveMacdIndicators retrieveMacdIndicators);
}
