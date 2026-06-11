package it.francesco.bonvecchio.tickers.infrastructure.web;

import it.francesco.bonvecchio.shared.domain.Market;
import it.francesco.bonvecchio.tickers.domain.model.Ticker;
import it.francesco.bonvecchio.tickers.infrastructure.web.dto.TickerQueryParamDto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class TickersWebMapperTest {

    private final TickersWebMapper mapper = new TickersWebMapperImpl();

    @Test
    void map_tickers_query_param_dto_maps_all_fields() {
        var dto = new TickerQueryParamDto();
        dto.setTicker("AAPL");
        dto.setSearch("apple");
        dto.setMarket(Market.STOCKS);
        dto.setType("CS");
        dto.setActive(true);

        var searchTickers = mapper.mapTickersQueryParamDto(dto);

        assertThat(searchTickers.ticker()).isEqualTo("AAPL");
        assertThat(searchTickers.search()).isEqualTo("apple");
        assertThat(searchTickers.market()).isEqualTo(Market.STOCKS);
        assertThat(searchTickers.type()).isEqualTo("CS");
        assertThat(searchTickers.active()).isTrue();
    }

    @Test
    void map_retrieved_tickers_dto_maps_list() {
        var ticker = new Ticker(true, "0000320193", "usd", "2026-01-01T00:00:00Z", "us",
                Market.STOCKS, "Apple Inc.", "XNAS", "AAPL", "CS");

        var dtos = mapper.mapRetrievedTickersDto(List.of(ticker));

        assertThat(dtos).hasSize(1);
        var dto = dtos.getFirst();
        assertThat(dto.ticker()).isEqualTo("AAPL");
        assertThat(dto.market()).isEqualTo(Market.STOCKS);
        assertThat(dto.name()).isEqualTo("Apple Inc.");
        assertThat(dto.active()).isTrue();
    }
}
