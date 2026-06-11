package it.francesco.bonvecchio.indicators.infrastructure.web;

import it.francesco.bonvecchio.indicators.infrastructure.web.dto.RetrieveIndicatorsQueryDto;
import it.francesco.bonvecchio.indicators.infrastructure.web.dto.RetrieveMacdQueryDto;
import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.SeriesType;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class IndicatorsWebMapperTest {

    private final IndicatorsWebMapper mapper = new IndicatorsWebMapperImpl();

    @Test
    void to_retrieve_indicators_from_dto_combines_ticker_and_query_params() {
        var dto = new RetrieveIndicatorsQueryDto();
        dto.setTimeSpan(TimeSpan.DAY);
        dto.setAdjusted(true);
        dto.setWindow(50);
        dto.setSeriesType(SeriesType.CLOSE);
        dto.setExpandUnderlying(true);
        dto.setOrder(Order.DESC);
        dto.setLimit(10);

        var retrieveIndicators = mapper.toRetrieveIndicatorsFromDto("AAPL", dto);

        assertThat(retrieveIndicators.ticker()).isEqualTo("AAPL");
        assertThat(retrieveIndicators.timeSpan()).isEqualTo(TimeSpan.DAY);
        assertThat(retrieveIndicators.adjusted()).isTrue();
        assertThat(retrieveIndicators.window()).isEqualTo(50);
        assertThat(retrieveIndicators.seriesType()).isEqualTo(SeriesType.CLOSE);
        assertThat(retrieveIndicators.expandUnderlying()).isTrue();
        assertThat(retrieveIndicators.order()).isEqualTo(Order.DESC);
        assertThat(retrieveIndicators.limit()).isEqualTo(10);
    }

    @Test
    void to_retrieve_macd_indicators_from_dto_combines_ticker_and_query_params() {
        var dto = new RetrieveMacdQueryDto();
        dto.setTimeSpan(TimeSpan.DAY);
        dto.setAdjusted(true);
        dto.setShortWindow(12);
        dto.setLongWindow(26);
        dto.setSignalWindow(9);
        dto.setSeriesType(SeriesType.CLOSE);
        dto.setExpandUnderlying(false);
        dto.setOrder(Order.DESC);
        dto.setLimit(10);

        var retrieveMacdIndicators = mapper.toRetrieveMacdIndicatorsFromDto("AAPL", dto);

        assertThat(retrieveMacdIndicators.ticker()).isEqualTo("AAPL");
        assertThat(retrieveMacdIndicators.timeSpan()).isEqualTo(TimeSpan.DAY);
        assertThat(retrieveMacdIndicators.adjusted()).isTrue();
        assertThat(retrieveMacdIndicators.shortWindow()).isEqualTo(12);
        assertThat(retrieveMacdIndicators.longWindow()).isEqualTo(26);
        assertThat(retrieveMacdIndicators.signalWindow()).isEqualTo(9);
        assertThat(retrieveMacdIndicators.seriesType()).isEqualTo(SeriesType.CLOSE);
        assertThat(retrieveMacdIndicators.expandUnderlying()).isFalse();
        assertThat(retrieveMacdIndicators.order()).isEqualTo(Order.DESC);
        assertThat(retrieveMacdIndicators.limit()).isEqualTo(10);
    }
}
