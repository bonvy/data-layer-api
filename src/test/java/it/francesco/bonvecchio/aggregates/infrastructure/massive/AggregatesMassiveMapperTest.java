package it.francesco.bonvecchio.aggregates.infrastructure.massive;

import it.francesco.bonvecchio.aggregates.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveAggregatesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveDailyOpenCloseResponseDto;
import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class AggregatesMassiveMapperTest {

    private final AggregatesMassiveMapper mapper = new AggregatesMassiveMapperImpl();

    @Test
    void to_bars_report_maps_results_to_bars() {
        var bar = new MassiveAggregatesResponseDto.BarDto(
                "AAPL", 1000.0, new BigDecimal("150.5"), new BigDecimal("149"),
                new BigDecimal("151"), new BigDecimal("152"), new BigDecimal("148"),
                1_700_000_000_000L, 500L, false);
        var dto = new MassiveAggregatesResponseDto("AAPL", 1, 1, true, List.of(bar), "OK", "req-1", null);

        var report = mapper.toBarsReport(dto);

        assertThat(report.ticker()).isEqualTo("AAPL");
        assertThat(report.queryCount()).isEqualTo(1);
        assertThat(report.resultsCount()).isEqualTo(1);
        assertThat(report.adjusted()).isTrue();
        assertThat(report.bars()).hasSize(1);
        var mappedBar = report.bars().getFirst();
        assertThat(mappedBar.ticker()).isEqualTo("AAPL");
        assertThat(mappedBar.open()).isEqualByComparingTo("149");
        assertThat(mappedBar.close()).isEqualByComparingTo("151");
        assertThat(mappedBar.high()).isEqualByComparingTo("152");
        assertThat(mappedBar.low()).isEqualByComparingTo("148");
        assertThat(mappedBar.timestamp()).isEqualTo(Instant.ofEpochMilli(1_700_000_000_000L));
        assertThat(mappedBar.transactions()).isEqualTo(500L);
        assertThat(mappedBar.otc()).isFalse();
    }

    @Test
    void to_daily_summary_maps_all_fields() {
        var dto = new MassiveDailyOpenCloseResponseDto("OK", "2026-01-02", "AAPL",
                new BigDecimal("150"), new BigDecimal("152"), new BigDecimal("149"),
                new BigDecimal("151"), 1000.0, new BigDecimal("151.5"), new BigDecimal("149.5"), false);

        var summary = mapper.toDailySummary(dto);

        assertThat(summary.symbol()).isEqualTo("AAPL");
        assertThat(summary.from()).isEqualTo(LocalDate.of(2026, 1, 2));
        assertThat(summary.open()).isEqualByComparingTo("150");
        assertThat(summary.high()).isEqualByComparingTo("152");
        assertThat(summary.low()).isEqualByComparingTo("149");
        assertThat(summary.close()).isEqualByComparingTo("151");
        assertThat(summary.volume()).isEqualTo(1000.0);
        assertThat(summary.afterHours()).isEqualByComparingTo("151.5");
        assertThat(summary.preMarket()).isEqualByComparingTo("149.5");
        assertThat(summary.otc()).isFalse();
    }

    @Test
    void to_massive_custom_bars_request_param_dto_maps_query_fields() {
        var retrieveCustomBars = new RetrieveCustomBars("AAPL", 1, TimeSpan.DAY,
                LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 31), true, Order.ASC, 100);

        var dto = mapper.toMassiveCustomBarsRequestParamDto(retrieveCustomBars);

        assertThat(dto.isAdjusted()).isTrue();
        assertThat(dto.getSort()).isEqualTo(Order.ASC);
        assertThat(dto.getLimit()).isEqualTo(100);
    }

    @Test
    void map_local_date_parses_iso_date_and_handles_null() {
        assertThat(mapper.mapLocalDate("2026-01-02")).isEqualTo(LocalDate.of(2026, 1, 2));
        assertThat(mapper.mapLocalDate(null)).isNull();
    }
}
