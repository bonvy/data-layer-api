package it.francesco.bonvecchio.fundamentals.domain.port.out;

import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortInterestResult;
import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortVolumeResult;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortInterest;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortVolume;

public interface FetchFundamentalsPort {

    FetchShortInterestResult fetchShortInterest(RetrieveShortInterest retrieveShortInterest);

    FetchShortVolumeResult fetchShortVolume(RetrieveShortVolume retrieveShortVolume);
}
