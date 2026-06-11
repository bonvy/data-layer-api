package it.francesco.bonvecchio.fundamentals.infrastructure.massive;

import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortInterestResult;
import it.francesco.bonvecchio.fundamentals.domain.model.FetchShortVolumeResult;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortInterest;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortVolume;
import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveShortInterestRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveShortVolumeRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveShortInterestResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveShortVolumeResponseDto;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FetchFundamentalsMassiveAdapterTest {

    @Mock
    MassiveApiClient massiveApiClient;

    FetchFundamentalsMassiveAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new FetchFundamentalsMassiveAdapter(massiveApiClient, new FundamentalsMassiveMapperImpl());
    }

    @Test
    void fetch_short_interest_returns_success_on_valid_response() {
        var shortInterestDto = new MassiveShortInterestResponseDto.ShortInterestDto(
                "AAPL", 120_000_000L, 50_000_000L, 2.4, "2026-05-29");
        var response = new MassiveShortInterestResponseDto(null, "req-1", List.of(shortInterestDto), "OK");
        when(massiveApiClient.fetchShortInterest(any(MassiveShortInterestRequestParamDto.class))).thenReturn(response);

        var result = adapter.fetchShortInterest(new RetrieveShortInterest("AAPL", null, null, null, null, null));

        assertThat(result).isInstanceOf(FetchShortInterestResult.Success.class);
        var success = (FetchShortInterestResult.Success) result;
        assertThat(success.shortInterests()).hasSize(1);
        assertThat(success.shortInterests().getFirst().settlementDate()).isEqualTo(LocalDate.of(2026, 5, 29));
        verify(massiveApiClient).fetchShortInterest(any(MassiveShortInterestRequestParamDto.class));
    }

    @Test
    void fetch_short_volume_returns_success_on_valid_response() {
        var shortVolumeDto = new MassiveShortVolumeResponseDto.ShortVolumeDto(
                "AAPL", "2026-06-01", 20_000_000L, 50_000_000L, 0.4,
                null, null, null, null, null, null, null, null, null, null);
        var response = new MassiveShortVolumeResponseDto(null, "req-1", List.of(shortVolumeDto), "OK");
        when(massiveApiClient.fetchShortVolume(any(MassiveShortVolumeRequestParamDto.class))).thenReturn(response);

        var result = adapter.fetchShortVolume(new RetrieveShortVolume("AAPL", null, null, null, null));

        assertThat(result).isInstanceOf(FetchShortVolumeResult.Success.class);
        var success = (FetchShortVolumeResult.Success) result;
        assertThat(success.shortVolumes()).hasSize(1);
        assertThat(success.shortVolumes().getFirst().shortVolumeRatio()).isEqualTo(0.4);
        verify(massiveApiClient).fetchShortVolume(any(MassiveShortVolumeRequestParamDto.class));
    }

    @Test
    void fetch_short_interest_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.FORBIDDEN);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchShortInterest(any(MassiveShortInterestRequestParamDto.class))).thenThrow(exception);

        var result = adapter.fetchShortInterest(new RetrieveShortInterest("AAPL", null, null, null, null, null));

        assertThat(result).isInstanceOf(FetchShortInterestResult.Failure.class);
        assertThat(((FetchShortInterestResult.Failure) result).status()).isEqualTo(Response.Status.FORBIDDEN);
    }

    @Test
    void fetch_short_volume_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.NOT_FOUND);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchShortVolume(any(MassiveShortVolumeRequestParamDto.class))).thenThrow(exception);

        var result = adapter.fetchShortVolume(new RetrieveShortVolume("AAPL", null, null, null, null));

        assertThat(result).isInstanceOf(FetchShortVolumeResult.Failure.class);
        assertThat(((FetchShortVolumeResult.Failure) result).status()).isEqualTo(Response.Status.NOT_FOUND);
    }
}
