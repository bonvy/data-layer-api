package it.francesco.bonvecchio.fundamentals.infrastructure.massive;

import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortInterestResult;
import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortVolumeResult;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortInterest;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortVolume;
import it.francesco.bonvecchio.fundamentals.domain.port.out.FetchFundamentalsPort;
import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
class FetchFundamentalsMassiveAdapter implements FetchFundamentalsPort {

    private final MassiveApiClient massiveApiClient;
    private final FundamentalsMassiveMapper fundamentalsMassiveMapper;
    private static final Logger logger = LoggerFactory.getLogger(FetchFundamentalsMassiveAdapter.class);

    public FetchFundamentalsMassiveAdapter(@RestClient MassiveApiClient massiveApiClient, FundamentalsMassiveMapper fundamentalsMassiveMapper) {
        this.massiveApiClient = massiveApiClient;
        this.fundamentalsMassiveMapper = fundamentalsMassiveMapper;
    }

    @Override
    public FetchShortInterestResult fetchShortInterest(RetrieveShortInterest retrieveShortInterest) {
        try {
            var params = fundamentalsMassiveMapper.toMassiveShortInterestRequestParamDto(retrieveShortInterest);
            var responseDto = massiveApiClient.fetchShortInterest(params);
            return new FetchShortInterestResult.Success(fundamentalsMassiveMapper.toShortInterests(responseDto.results()));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching short interest", e);
            return new FetchShortInterestResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }

    @Override
    public FetchShortVolumeResult fetchShortVolume(RetrieveShortVolume retrieveShortVolume) {
        try {
            var params = fundamentalsMassiveMapper.toMassiveShortVolumeRequestParamDto(retrieveShortVolume);
            var responseDto = massiveApiClient.fetchShortVolume(params);
            return new FetchShortVolumeResult.Success(fundamentalsMassiveMapper.toShortVolumes(responseDto.results()));
        } catch (WebApplicationException e) {
            logger.error("Error while fetching short volume", e);
            return new FetchShortVolumeResult.Failure(e.getMessage(), e.getResponse().getStatusInfo().toEnum());
        }
    }
}
