package it.francesco.bonvecchio.aggregates.infrastructure.web;

import it.francesco.bonvecchio.aggregates.infrastructure.web.dto.RetrieveBarsQueryDto;
import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class AggregatesWebMapperTest {

    private final AggregatesWebMapper mapper = new AggregatesWebMapperImpl();

    @Test
    void to_retrieve_custom_bars_from_dto_combines_path_and_query_params() {
        var dto = new RetrieveBarsQueryDto();
        dto.setAdjusted(true);
        dto.setSort(Order.ASC);
        dto.setLimit(100);

        var retrieveCustomBars = mapper.toRetrieveCustomBarsFromDto(
                "AAPL", 1, TimeSpan.DAY, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 31), dto);

        assertThat(retrieveCustomBars.ticker()).isEqualTo("AAPL");
        assertThat(retrieveCustomBars.multiplier()).isEqualTo(1);
        assertThat(retrieveCustomBars.timeSpan()).isEqualTo(TimeSpan.DAY);
        assertThat(retrieveCustomBars.from()).isEqualTo(LocalDate.of(2026, 1, 1));
        assertThat(retrieveCustomBars.to()).isEqualTo(LocalDate.of(2026, 1, 31));
        assertThat(retrieveCustomBars.adjusted()).isTrue();
        assertThat(retrieveCustomBars.sort()).isEqualTo(Order.ASC);
        assertThat(retrieveCustomBars.limit()).isEqualTo(100);
    }
}
