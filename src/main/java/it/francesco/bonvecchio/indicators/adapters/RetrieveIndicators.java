package it.francesco.bonvecchio.indicators.adapters;

import it.francesco.bonvecchio.api.client.com.massive.models.dto.request.MassiveTickerIndicatorRequestParamDto;
import it.francesco.bonvecchio.api.client.com.massive.models.dto.response.MassiveIndicatorsResponseResponseDto;

@FunctionalInterface
public interface RetrieveIndicators {
    MassiveIndicatorsResponseResponseDto retrieveIndicators(MassiveTickerIndicatorRequestParamDto retriveIndicators);
}
