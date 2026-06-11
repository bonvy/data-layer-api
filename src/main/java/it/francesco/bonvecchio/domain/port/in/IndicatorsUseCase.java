package it.francesco.bonvecchio.domain.port.in;

import it.francesco.bonvecchio.domain.model.FetchIndicatorsResult;
import it.francesco.bonvecchio.domain.model.FetchMacdResult;
import it.francesco.bonvecchio.domain.model.RetrieveIndicators;
import it.francesco.bonvecchio.domain.model.RetrieveMacdIndicators;

public interface IndicatorsUseCase {

    FetchIndicatorsResult fetchSmaData(RetrieveIndicators retrieveIndicators);

    FetchIndicatorsResult fetchEmaData(RetrieveIndicators retrieveIndicators);

    FetchIndicatorsResult fetchRsiData(RetrieveIndicators retrieveIndicators);

    FetchMacdResult fetchMacdData(RetrieveMacdIndicators retrieveMacdIndicators);
}
