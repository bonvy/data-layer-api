package it.francesco.bonvecchio.application;

import it.francesco.bonvecchio.domain.model.FetchShortInterestResult;
import it.francesco.bonvecchio.domain.model.FetchShortVolumeResult;
import it.francesco.bonvecchio.domain.model.RetrieveShortInterest;
import it.francesco.bonvecchio.domain.model.RetrieveShortVolume;
import it.francesco.bonvecchio.domain.port.in.FundamentalsUseCase;
import it.francesco.bonvecchio.domain.port.out.FetchFundamentalsPort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
class FundamentalsService implements FundamentalsUseCase {

    private final FetchFundamentalsPort fetchFundamentalsPort;

    public FundamentalsService(FetchFundamentalsPort fetchFundamentalsPort) {
        this.fetchFundamentalsPort = fetchFundamentalsPort;
    }

    @Override
    public FetchShortInterestResult fetchShortInterest(RetrieveShortInterest retrieveShortInterest) {
        return fetchFundamentalsPort.fetchShortInterest(retrieveShortInterest);
    }

    @Override
    public FetchShortVolumeResult fetchShortVolume(RetrieveShortVolume retrieveShortVolume) {
        return fetchFundamentalsPort.fetchShortVolume(retrieveShortVolume);
    }
}
