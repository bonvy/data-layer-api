package it.francesco.bonvecchio.domain.port.in;

import it.francesco.bonvecchio.domain.model.FetchDividendsResult;
import it.francesco.bonvecchio.domain.model.FetchSplitsResult;
import it.francesco.bonvecchio.domain.model.RetrieveDividends;
import it.francesco.bonvecchio.domain.model.RetrieveSplits;

public interface CorporateActionsUseCase {

    FetchSplitsResult fetchSplits(RetrieveSplits retrieveSplits);

    FetchDividendsResult fetchDividends(RetrieveDividends retrieveDividends);
}
