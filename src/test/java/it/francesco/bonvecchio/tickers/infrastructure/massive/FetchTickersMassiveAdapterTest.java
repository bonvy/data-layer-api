package it.francesco.bonvecchio.tickers.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.MassiveApiClient;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveRelatedCompaniesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickerOverviewResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickerTypesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickersResponseDto;
import it.francesco.bonvecchio.shared.domain.Market;
import it.francesco.bonvecchio.tickers.domain.model.FetchRelatedTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerOverviewResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickerTypesResult;
import it.francesco.bonvecchio.tickers.domain.model.FetchTickersResult;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerOverview;
import it.francesco.bonvecchio.tickers.domain.model.RetrieveTickerTypes;
import it.francesco.bonvecchio.tickers.domain.model.SearchTickers;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class FetchTickersMassiveAdapterTest {

    @Mock
    MassiveApiClient massiveApiClient;

    FetchTickersMassiveAdapter adapter;

    @BeforeEach
    void setUp() {
        adapter = new FetchTickersMassiveAdapter(massiveApiClient, new TickersMassiveMapperImpl());
    }

    @Test
    void fetch_tickers_returns_found_on_success() {
        var resultDto = new MassiveTickersResponseDto.TickerResultDto(
                true, "0000320193", "BBG000B9XRY4", "usd", "2026-01-01T00:00:00Z",
                "us", "stocks", "Apple Inc.", "XNAS", "BBG001S5N8V8", "AAPL", "CS");
        var responseDto = new MassiveTickersResponseDto(1, null, "req-1", List.of(resultDto), "OK");
        when(massiveApiClient.fetchTickers(any())).thenReturn(responseDto);

        var result = adapter.fetchTickers(new SearchTickers("AAPL", null, Market.STOCKS, null, true));

        assertThat(result).isInstanceOf(FetchTickersResult.Found.class);
        var found = (FetchTickersResult.Found) result;
        assertThat(found.tickers()).hasSize(1);
        assertThat(found.tickers().getFirst().ticker()).isEqualTo("AAPL");
        assertThat(found.tickers().getFirst().market()).isEqualTo(Market.STOCKS);
    }

    @Test
    void fetch_tickers_returns_bad_request_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatus()).thenReturn(400);
        when(response.getStatusInfo()).thenReturn(Response.Status.BAD_REQUEST);
        when(response.readEntity(String.class)).thenReturn("invalid market");
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchTickers(any())).thenThrow(exception);

        var searchTickers = new SearchTickers(null, null, null, "bogus", true);
        var result = adapter.fetchTickers(searchTickers);

        assertThat(result).isInstanceOf(FetchTickersResult.BadRequest.class);
        assertThat(((FetchTickersResult.BadRequest) result).searchTickers()).isSameAs(searchTickers);
    }

    @Test
    void fetch_ticker_overview_returns_success_on_valid_response() {
        var overviewDto = new MassiveTickerOverviewResponseDto.TickerOverviewDto(
                true,
                new MassiveTickerOverviewResponseDto.AddressDto("One Apple Park Way", "Cupertino", "95014", "CA"),
                new MassiveTickerOverviewResponseDto.BrandingDto("icon-url", "logo-url"),
                "0000320193", "BBG000B9XRY4", "usd", null, "Apple designs smartphones.",
                "https://www.apple.com", "1980-12-12", "us", "stocks", 3_000_000_000_000.0,
                "Apple Inc.", "(408) 996-1010", "XNAS", 100.0, "BBG001S5N8V8", 15_000_000_000L,
                "3571", "ELECTRONIC COMPUTERS", "AAPL", "AAPL", null, 150_000L, "CS", 15_500_000_000L);
        var responseDto = new MassiveTickerOverviewResponseDto("req-1", overviewDto, "OK");
        when(massiveApiClient.fetchTickerOverview(eq("AAPL"), eq("2026-01-02"))).thenReturn(responseDto);

        var result = adapter.fetchTickerOverview(new RetrieveTickerOverview("AAPL", LocalDate.of(2026, 1, 2)));

        assertThat(result).isInstanceOf(FetchTickerOverviewResult.Success.class);
        var success = (FetchTickerOverviewResult.Success) result;
        assertThat(success.tickerOverview().ticker()).isEqualTo("AAPL");
        assertThat(success.tickerOverview().market()).isEqualTo(Market.STOCKS);
        assertThat(success.tickerOverview().listDate()).isEqualTo(LocalDate.of(1980, 12, 12));
        assertThat(success.tickerOverview().address().city()).isEqualTo("Cupertino");
    }

    @Test
    void fetch_ticker_overview_returns_failure_on_web_application_exception() {
        var response = mock(Response.class);
        when(response.getStatusInfo()).thenReturn(Response.Status.NOT_FOUND);
        var exception = new WebApplicationException(response);
        when(massiveApiClient.fetchTickerOverview(eq("UNKNOWN"), isNull())).thenThrow(exception);

        var result = adapter.fetchTickerOverview(new RetrieveTickerOverview("UNKNOWN", null));

        assertThat(result).isInstanceOf(FetchTickerOverviewResult.Failure.class);
        assertThat(((FetchTickerOverviewResult.Failure) result).status()).isEqualTo(Response.Status.NOT_FOUND);
    }

    @Test
    void fetch_ticker_types_returns_success_on_valid_response() {
        var typeDto = new MassiveTickerTypesResponseDto.TickerTypeDto("stocks", "CS", "Common Stock", "us");
        var responseDto = new MassiveTickerTypesResponseDto(1, "req-1", List.of(typeDto), "OK");
        when(massiveApiClient.fetchTickerTypes(eq("stocks"), eq("us"))).thenReturn(responseDto);

        var result = adapter.fetchTickerTypes(new RetrieveTickerTypes("stocks", "us"));

        assertThat(result).isInstanceOf(FetchTickerTypesResult.Success.class);
        var success = (FetchTickerTypesResult.Success) result;
        assertThat(success.tickerTypes()).hasSize(1);
        assertThat(success.tickerTypes().getFirst().code()).isEqualTo("CS");
    }

    @Test
    void fetch_related_tickers_returns_success_on_valid_response() {
        var responseDto = new MassiveRelatedCompaniesResponseDto("req-1",
                List.of(new MassiveRelatedCompaniesResponseDto.RelatedCompanyDto("MSFT"),
                        new MassiveRelatedCompaniesResponseDto.RelatedCompanyDto("GOOGL")),
                "OK", "AAPL");
        when(massiveApiClient.fetchRelatedCompanies("AAPL")).thenReturn(responseDto);

        var result = adapter.fetchRelatedTickers("AAPL");

        assertThat(result).isInstanceOf(FetchRelatedTickersResult.Success.class);
        var success = (FetchRelatedTickersResult.Success) result;
        assertThat(success.relatedTickers().ticker()).isEqualTo("AAPL");
        assertThat(success.relatedTickers().related()).containsExactly("MSFT", "GOOGL");
    }
}
