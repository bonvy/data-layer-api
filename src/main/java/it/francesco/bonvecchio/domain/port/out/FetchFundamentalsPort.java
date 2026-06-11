package it.francesco.bonvecchio.domain.port.out;

import it.francesco.bonvecchio.domain.model.FetchShortInterestResult;
import it.francesco.bonvecchio.domain.model.FetchShortVolumeResult;
import it.francesco.bonvecchio.domain.model.RetrieveShortInterest;
import it.francesco.bonvecchio.domain.model.RetrieveShortVolume;

public interface FetchFundamentalsPort {

    FetchShortInterestResult fetchShortInterest(RetrieveShortInterest retrieveShortInterest);

    FetchShortVolumeResult fetchShortVolume(RetrieveShortVolume retrieveShortVolume);
}
