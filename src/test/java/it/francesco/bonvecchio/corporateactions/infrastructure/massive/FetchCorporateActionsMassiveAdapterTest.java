package it.francesco.bonvecchio.corporateactions.infrastructure.massive;

import it.francesco.bonvecchio.corporateactions.domain.model.FetchDividendsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.FetchSplitsResult;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveDividends;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveSplits;
import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveDividendsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveSplitsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveDividendsResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveSplitsResponseDto;
import it.francesco.bonvecchio.shared.domain.AdjustmentType;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FetchCorporateActionsMassiveAdapterTest {

    @Mock
    MassiveApiClient massiveApiClient;

    FetchCorporateActionsMassiveAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new FetchCorporateActionsMassiveAdapter(massiveApiClient, new CorporateActionsMassiveMapperImpl());
    }

    @Test
    void fetch_splits_returns_success_on_valid_response() {
        var splitDto = new MassiveSplitsResponseDto.SplitDto("split-1", "AAPL",
                AdjustmentType.FORWARD_SPLIT, "2020-08-31", new BigDecimal("1"),
                new BigDecimal("4"), new BigDecimal("0.25"));
        var response = new MassiveSplitsResponseDto(null, "req-1", List.of(splitDto), "OK");
        when(massiveApiClient.fetchSplits(any(MassiveSplitsRequestParamDto.class))).thenReturn(response);

        var result = adapter.fetchSplits(new RetrieveSplits("AAPL", null, null, null, null));

        assertThat(result).isInstanceOf(FetchSplitsResult.Success.class);
        var success = (FetchSplitsResult.Success) result;
        assertThat(success.splits()).hasSize(1);
        assertThat(success.splits().getFirst().executionDate()).isEqualTo(LocalDate.of(2020, 8, 31));
        verify(massiveApiClient).fetchSplits(any(MassiveSplitsRequestParamDto.class));
    }

    @Test
    void fetch_dividends_returns_success_on_valid_response() {
        var dividendDto = new MassiveDividendsResponseDto.DividendDto("div-1", "AAPL",
                new BigDecimal("0.24"), "USD", "2026-01-29", "regular", "2026-02-10",
                4, "2026-02-13", "2026-02-10", new BigDecimal("0.24"), new BigDecimal("1"));
        var response = new MassiveDividendsResponseDto(null, "req-1", List.of(dividendDto), "OK");
        when(massiveApiClient.fetchDividends(any(MassiveDividendsRequestParamDto.class))).thenReturn(response);

        var result = adapter.fetchDividends(new RetrieveDividends("AAPL", null, null, null, null, null));

        assertThat(result).isInstanceOf(FetchDividendsResult.Success.class);
        var success = (FetchDividendsResult.Success) result;
        assertThat(success.dividends()).hasSize(1);
        assertThat(success.dividends().getFirst().cashAmount()).isEqualByComparingTo("0.24");
        verify(massiveApiClient).fetchDividends(any(MassiveDividendsRequestParamDto.class));
    }

    @Test
    void fetch_splits_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.FORBIDDEN);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchSplits(any(MassiveSplitsRequestParamDto.class))).thenThrow(exception);

        var result = adapter.fetchSplits(new RetrieveSplits("AAPL", null, null, null, null));

        assertThat(result).isInstanceOf(FetchSplitsResult.Failure.class);
        assertThat(((FetchSplitsResult.Failure) result).status()).isEqualTo(Response.Status.FORBIDDEN);
    }

    @Test
    void fetch_dividends_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.NOT_FOUND);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchDividends(any(MassiveDividendsRequestParamDto.class))).thenThrow(exception);

        var result = adapter.fetchDividends(new RetrieveDividends("AAPL", null, null, null, null, null));

        assertThat(result).isInstanceOf(FetchDividendsResult.Failure.class);
        assertThat(((FetchDividendsResult.Failure) result).status()).isEqualTo(Response.Status.NOT_FOUND);
    }
}
