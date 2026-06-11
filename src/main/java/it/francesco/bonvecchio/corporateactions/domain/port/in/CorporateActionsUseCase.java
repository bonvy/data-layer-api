package it.francesco.bonvecchio.corporateactions.domain.port.in;

import it.francesco.bonvecchio.corporateactions.domain.model.FetchDividendsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.FetchSplitsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveDividends;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveSplits;

public interface CorporateActionsUseCase {

    FetchSplitsResult fetchSplits(RetrieveSplits retrieveSplits);

    FetchDividendsResult fetchDividends(RetrieveDividends retrieveDividends);
}
