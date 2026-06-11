package it.francesco.bonvecchio.aggregates.infrastructure.massive;

import it.francesco.bonvecchio.aggregates.domain.model.FetchBarsResult;
import it.francesco.bonvecchio.aggregates.domain.model.FetchDailySummaryResult;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveDailySummary;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveGroupedBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrievePreviousBar;
import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveAggregatesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveDailyOpenCloseResponseDto;
import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class FetchAggregatesMassiveAdapterTest {

    @Mock
    MassiveApiClient massiveApiClient;

    FetchAggregatesMassiveAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new FetchAggregatesMassiveAdapter(massiveApiClient, new AggregatesMassiveMapperImpl());
    }

    private MassiveAggregatesResponseDto sampleResponse() {
        var bar = new MassiveAggregatesResponseDto.BarDto(
                "AAPL", 1000.0, new BigDecimal("150.5"), new BigDecimal("149"),
                new BigDecimal("151"), new BigDecimal("152"), new BigDecimal("148"),
                1_700_000_000_000L, 500L, null);
        return new MassiveAggregatesResponseDto("AAPL", 1, 1, true, List.of(bar), "OK", "req-1", null);
    }

    @Test
    void fetch_custom_bars_returns_success_on_valid_response() {
        var retrieveCustomBars = new RetrieveCustomBars("AAPL", 1, TimeSpan.DAY,
                LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 31), true, Order.ASC, 100);
        when(massiveApiClient.fetchCustomBars(eq("AAPL"), anyInt(), eq(TimeSpan.DAY),
                eq("2026-01-01"), eq("2026-01-31"), any())).thenReturn(sampleResponse());

        var result = adapter.fetchCustomBars(retrieveCustomBars);

        assertThat(result).isInstanceOf(FetchBarsResult.Success.class);
        var success = (FetchBarsResult.Success) result;
        assertThat(success.barsReport().ticker()).isEqualTo("AAPL");
        assertThat(success.barsReport().bars()).hasSize(1);
        assertThat(success.barsReport().bars().getFirst().open()).isEqualByComparingTo("149");
        verify(massiveApiClient).fetchCustomBars(eq("AAPL"), anyInt(), eq(TimeSpan.DAY),
                eq("2026-01-01"), eq("2026-01-31"), any());
    }

    @Test
    void fetch_previous_day_bar_returns_success_on_valid_response() {
        when(massiveApiClient.fetchPreviousDayBar(eq("AAPL"), anyBoolean())).thenReturn(sampleResponse());

        var result = adapter.fetchPreviousDayBar(new RetrievePreviousBar("AAPL", true));

        assertThat(result).isInstanceOf(FetchBarsResult.Success.class);
        verify(massiveApiClient).fetchPreviousDayBar("AAPL", true);
    }

    @Test
    void fetch_daily_summary_returns_success_on_valid_response() {
        var response = new MassiveDailyOpenCloseResponseDto("OK", "2026-01-02", "AAPL",
                new BigDecimal("150"), new BigDecimal("152"), new BigDecimal("149"),
                new BigDecimal("151"), 1000.0, new BigDecimal("151.5"), new BigDecimal("149.5"), null);
        when(massiveApiClient.fetchDailyOpenClose(eq("AAPL"), eq("2026-01-02"), anyBoolean())).thenReturn(response);

        var result = adapter.fetchDailySummary(new RetrieveDailySummary("AAPL", LocalDate.of(2026, 1, 2), true));

        assertThat(result).isInstanceOf(FetchDailySummaryResult.Success.class);
        var success = (FetchDailySummaryResult.Success) result;
        assertThat(success.dailySummary().symbol()).isEqualTo("AAPL");
        assertThat(success.dailySummary().from()).isEqualTo(LocalDate.of(2026, 1, 2));
        assertThat(success.dailySummary().close()).isEqualByComparingTo("151");
    }

    @Test
    void fetch_grouped_daily_bars_returns_success_on_valid_response() {
        when(massiveApiClient.fetchGroupedDailyBars(eq("2026-01-02"), anyBoolean(), anyBoolean())).thenReturn(sampleResponse());

        var result = adapter.fetchGroupedDailyBars(new RetrieveGroupedBars(LocalDate.of(2026, 1, 2), true, false));

        assertThat(result).isInstanceOf(FetchBarsResult.Success.class);
        verify(massiveApiClient).fetchGroupedDailyBars("2026-01-02", true, false);
    }

    @Test
    void fetch_previous_day_bar_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.NOT_FOUND);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchPreviousDayBar(eq("AAPL"), anyBoolean())).thenThrow(exception);

        var result = adapter.fetchPreviousDayBar(new RetrievePreviousBar("AAPL", true));

        assertThat(result).isInstanceOf(FetchBarsResult.Failure.class);
        assertThat(((FetchBarsResult.Failure) result).status()).isEqualTo(Response.Status.NOT_FOUND);
    }

    @Test
    void fetch_daily_summary_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.FORBIDDEN);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchDailyOpenClose(eq("AAPL"), eq("2026-01-02"), anyBoolean())).thenThrow(exception);

        var result = adapter.fetchDailySummary(new RetrieveDailySummary("AAPL", LocalDate.of(2026, 1, 2), true));

        assertThat(result).isInstanceOf(FetchDailySummaryResult.Failure.class);
        assertThat(((FetchDailySummaryResult.Failure) result).status()).isEqualTo(Response.Status.FORBIDDEN);
    }
}
