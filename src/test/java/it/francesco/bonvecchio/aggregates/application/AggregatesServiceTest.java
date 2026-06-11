package it.francesco.bonvecchio.aggregates.application;

import it.francesco.bonvecchio.aggregates.domain.model.BarsReport;
import it.francesco.bonvecchio.aggregates.domain.model.DailySummary;
import it.francesco.bonvecchio.aggregates.domain.model.FetchBarsResult;
import it.francesco.bonvecchio.aggregates.domain.model.FetchDailySummaryResult;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveDailySummary;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveGroupedBars;
import it.francesco.bonvecchio.aggregates.domain.model.RetrievePreviousBar;
import it.francesco.bonvecchio.aggregates.domain.port.out.FetchAggregatesPort;
import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AggregatesServiceTest {

    @Mock
    FetchAggregatesPort fetchAggregatesPort;

    AggregatesService aggregatesService;

    @BeforeEach
    void setUp() {
        aggregatesService = new AggregatesService(fetchAggregatesPort);
    }

    @Test
    void fetch_custom_bars_delegates_to_port() {
        var retrieveCustomBars = new RetrieveCustomBars("AAPL", 1, TimeSpan.DAY,
                LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 31), true, Order.ASC, 100);
        var expected = new FetchBarsResult.Success(new BarsReport("AAPL", 1, 1, true, List.of()));
        when(fetchAggregatesPort.fetchCustomBars(retrieveCustomBars)).thenReturn(expected);

        var result = aggregatesService.fetchCustomBars(retrieveCustomBars);

        assertThat(result).isSameAs(expected);
        verify(fetchAggregatesPort).fetchCustomBars(retrieveCustomBars);
    }

    @Test
    void fetch_previous_day_bar_delegates_to_port() {
        var retrievePreviousBar = new RetrievePreviousBar("AAPL", true);
        var expected = new FetchBarsResult.Success(new BarsReport("AAPL", 1, 1, true, List.of()));
        when(fetchAggregatesPort.fetchPreviousDayBar(retrievePreviousBar)).thenReturn(expected);

        var result = aggregatesService.fetchPreviousDayBar(retrievePreviousBar);

        assertThat(result).isSameAs(expected);
        verify(fetchAggregatesPort).fetchPreviousDayBar(retrievePreviousBar);
    }

    @Test
    void fetch_daily_summary_delegates_to_port() {
        var retrieveDailySummary = new RetrieveDailySummary("AAPL", LocalDate.of(2026, 1, 2), true);
        var expected = new FetchDailySummaryResult.Success(new DailySummary(
                "AAPL", LocalDate.of(2026, 1, 2), new BigDecimal("150"), new BigDecimal("152"),
                new BigDecimal("149"), new BigDecimal("151"), 1000.0, new BigDecimal("151.5"),
                new BigDecimal("149.5"), false));
        when(fetchAggregatesPort.fetchDailySummary(retrieveDailySummary)).thenReturn(expected);

        var result = aggregatesService.fetchDailySummary(retrieveDailySummary);

        assertThat(result).isSameAs(expected);
        verify(fetchAggregatesPort).fetchDailySummary(retrieveDailySummary);
    }

    @Test
    void fetch_grouped_daily_bars_delegates_to_port() {
        var retrieveGroupedBars = new RetrieveGroupedBars(LocalDate.of(2026, 1, 2), true, false);
        var expected = new FetchBarsResult.Success(new BarsReport(null, 1, 1, true, List.of()));
        when(fetchAggregatesPort.fetchGroupedDailyBars(retrieveGroupedBars)).thenReturn(expected);

        var result = aggregatesService.fetchGroupedDailyBars(retrieveGroupedBars);

        assertThat(result).isSameAs(expected);
        verify(fetchAggregatesPort).fetchGroupedDailyBars(retrieveGroupedBars);
    }
}
