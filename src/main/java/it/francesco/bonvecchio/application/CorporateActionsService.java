package it.francesco.bonvecchio.application;

import it.francesco.bonvecchio.domain.model.FetchDividendsResult;
import it.francesco.bonvecchio.domain.model.FetchSplitsResult;
import it.francesco.bonvecchio.domain.model.RetrieveDividends;
import it.francesco.bonvecchio.domain.model.RetrieveSplits;
import it.francesco.bonvecchio.domain.port.in.CorporateActionsUseCase;
import it.francesco.bonvecchio.domain.port.out.FetchCorporateActionsPort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
class CorporateActionsService implements CorporateActionsUseCase {

    private final FetchCorporateActionsPort fetchCorporateActionsPort;

    public CorporateActionsService(FetchCorporateActionsPort fetchCorporateActionsPort) {
        this.fetchCorporateActionsPort = fetchCorporateActionsPort;
    }

    @Override
    public FetchSplitsResult fetchSplits(RetrieveSplits retrieveSplits) {
        return fetchCorporateActionsPort.fetchSplits(retrieveSplits);
    }

    @Override
    public FetchDividendsResult fetchDividends(RetrieveDividends retrieveDividends) {
        return fetchCorporateActionsPort.fetchDividends(retrieveDividends);
    }
}
