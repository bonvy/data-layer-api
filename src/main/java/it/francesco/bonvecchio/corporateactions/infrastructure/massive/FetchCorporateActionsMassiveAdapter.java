package it.francesco.bonvecchio.corporateactions.infrastructure.massive;

import it.francesco.bonvecchio.corporateactions.domain.model.FetchDividendsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.FetchSplitsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveDividends;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveSplits;
import it.francesco.bonvecchio.corporateactions.domain.port.out.FetchCorporateActionsPort;
import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
class FetchCorporateActionsMassiveAdapter implements FetchCorporateActionsPort {

    private final MassiveApiClient massiveApiClient;
    private final CorporateActionsMassiveMapper corporateActionsMassiveMapper;
    private static final Logger logger = LoggerFactory.getLogger(FetchCorporateActionsMassiveAdapter.class);

    public FetchCorporateActionsMassiveAdapter(@RestClient MassiveApiClient massiveApiClient, CorporateActionsMassiveMapper corporateActionsMassiveMapper) {
        this.massiveApiClient = massiveApiClient;
        this.corporateActionsMassiveMapper = corporateActionsMassiveMapper;
    }

    @Override
    public FetchSplitsResult fetchSplits(RetrieveSplits retrieveSplits) {
        try {
            var params = corporateActionsMassiveMapper.toMassiveSplitsRequestParamDto(retrieveSplits);
            var responseDto = massiveApiClient.fetchSplits(params);
            return new FetchSplitsResult.Success(corporateActionsMassiveMapper.toSplits(responseDto.results()));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching splits", e);
            return new FetchSplitsResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }

    @Override
    public FetchDividendsResult fetchDividends(RetrieveDividends retrieveDividends) {
        try {
            var params = corporateActionsMassiveMapper.toMassiveDividendsRequestParamDto(retrieveDividends);
            var responseDto = massiveApiClient.fetchDividends(params);
            return new FetchDividendsResult.Success(corporateActionsMassiveMapper.toDividends(responseDto.results()));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching dividends", e);
            return new FetchDividendsResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }
}
