package it.francesco.bonvecchio.tickers.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveRelatedCompaniesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickerOverviewResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickerTypesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickersResponseDto;
import it.francesco.bonvecchio.shared.domain.Market;
import it.francesco.bonvecchio.tickers.domain.model.SearchTickers;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class TickersMassiveMapperTest {

    private final TickersMassiveMapper mapper = new TickersMassiveMapperImpl();

    @Test
    void map_massive_request_param_dto_maps_all_fields() {
        var searchTickers = new SearchTickers("AAPL", "apple", Market.STOCKS, "CS", true);

        var dto = mapper.mapMassiveRequestParamDto(searchTickers);

        assertThat(dto.getTicker()).isEqualTo("AAPL");
        assertThat(dto.getSearch()).isEqualTo("apple");
        assertThat(dto.getMarket()).isEqualTo(Market.STOCKS);
        assertThat(dto.getType()).isEqualTo("CS");
        assertThat(dto.isActive()).isTrue();
    }

    @Test
    void map_ticker_maps_market_string_to_enum() {
        var resultDto = new MassiveTickersResponseDto.TickerResultDto(
                true, "0000320193", "BBG000B9XRY4", "usd", "2026-01-01T00:00:00Z",
                "us", "stocks", "Apple Inc.", "XNAS", "BBG001S5N8V8", "AAPL", "CS");

        var ticker = mapper.mapTicker(resultDto);

        assertThat(ticker.ticker()).isEqualTo("AAPL");
        assertThat(ticker.market()).isEqualTo(Market.STOCKS);
        assertThat(ticker.name()).isEqualTo("Apple Inc.");
        assertThat(ticker.cik()).isEqualTo("0000320193");
        assertThat(ticker.currencyName()).isEqualTo("usd");
        assertThat(ticker.primaryExchange()).isEqualTo("XNAS");
        assertThat(ticker.type()).isEqualTo("CS");
        assertThat(ticker.active()).isTrue();
    }

    @Test
    void map_tickers_massive_response_dto_maps_list() {
        var resultDto = new MassiveTickersResponseDto.TickerResultDto(
                true, null, null, "usd", null, "us", "crypto", "Bitcoin", null, null, "X:BTCUSD", null);

        var tickers = mapper.mapTickersMassiveResponseDto(List.of(resultDto));

        assertThat(tickers).hasSize(1);
        assertThat(tickers.getFirst().market()).isEqualTo(Market.CRYPTO);
        assertThat(tickers.getFirst().ticker()).isEqualTo("X:BTCUSD");
    }

    @Test
    void map_ticker_overview_maps_nested_records_and_dates() {
        var overviewDto = new MassiveTickerOverviewResponseDto.TickerOverviewDto(
                true,
                new MassiveTickerOverviewResponseDto.AddressDto("One Apple Park Way", "Cupertino", "95014", "CA"),
                new MassiveTickerOverviewResponseDto.BrandingDto("icon-url", "logo-url"),
                "0000320193", "BBG000B9XRY4", "usd", null, "Apple designs smartphones.",
                "https://www.apple.com", "1980-12-12", "us", "stocks", 3_000_000_000_000.0,
                "Apple Inc.", "(408) 996-1010", "XNAS", 100.0, "BBG001S5N8V8", 15_000_000_000L,
                "3571", "ELECTRONIC COMPUTERS", "AAPL", "AAPL", null, 150_000L, "CS", 15_500_000_000L);

        var overview = mapper.mapTickerOverview(overviewDto);

        assertThat(overview.ticker()).isEqualTo("AAPL");
        assertThat(overview.market()).isEqualTo(Market.STOCKS);
        assertThat(overview.listDate()).isEqualTo(LocalDate.of(1980, 12, 12));
        assertThat(overview.marketCap()).isEqualTo(3_000_000_000_000.0);
        assertThat(overview.address().address1()).isEqualTo("One Apple Park Way");
        assertThat(overview.address().postalCode()).isEqualTo("95014");
        assertThat(overview.branding().logoUrl()).isEqualTo("logo-url");
        assertThat(overview.totalEmployees()).isEqualTo(150_000L);
    }

    @Test
    void map_ticker_types_maps_list() {
        var typeDto = new MassiveTickerTypesResponseDto.TickerTypeDto("stocks", "CS", "Common Stock", "us");

        var types = mapper.mapTickerTypes(List.of(typeDto));

        assertThat(types).hasSize(1);
        assertThat(types.getFirst().assetClass()).isEqualTo("stocks");
        assertThat(types.getFirst().code()).isEqualTo("CS");
        assertThat(types.getFirst().description()).isEqualTo("Common Stock");
        assertThat(types.getFirst().locale()).isEqualTo("us");
    }

    @Test
    void map_related_tickers_flattens_results_to_ticker_strings() {
        var dto = new MassiveRelatedCompaniesResponseDto("req-1",
                List.of(new MassiveRelatedCompaniesResponseDto.RelatedCompanyDto("MSFT"),
                        new MassiveRelatedCompaniesResponseDto.RelatedCompanyDto("GOOGL")),
                "OK", "AAPL");

        var relatedTickers = mapper.mapRelatedTickers(dto);

        assertThat(relatedTickers.ticker()).isEqualTo("AAPL");
        assertThat(relatedTickers.related()).containsExactly("MSFT", "GOOGL");
    }
}
