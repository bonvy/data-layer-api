package it.francesco.bonvecchio.infrastructure.client.massive;


import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveCustomBarsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveDividendsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveNewsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveSearchTickersRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveShortInterestRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveShortVolumeRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveSplitsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveTickerIndicatorRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveTickerMacdRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveAggregatesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveDailyOpenCloseResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveDividendsResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveExchangesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveIndicatorsResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMacdResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMarketHolidayDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMarketStatusResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveNewsResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveRelatedCompaniesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveShortInterestResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveShortVolumeResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveSplitsResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickerOverviewResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickerTypesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickersResponseDto;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.jspecify.annotations.NonNull;

import java.util.List;


@RegisterRestClient(configKey = "massive-api")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface MassiveApiClient {

    @GET
    @Path("/v3/reference/tickers")
    MassiveTickersResponseDto fetchTickers(@BeanParam  MassiveSearchTickersRequestParamDto massiveSearchTickersRequestParamDto);

    @GET
    @Path("/v3/reference/tickers/types")
    MassiveTickerTypesResponseDto fetchTickerTypes(@QueryParam("asset_class") String assetClass, @QueryParam("locale") String locale);

    @GET
    @Path("/v3/reference/tickers/{ticker}")
    MassiveTickerOverviewResponseDto fetchTickerOverview(@PathParam("ticker") @NonNull String ticker, @QueryParam("date") String date);

    @GET
    @Path("/v1/related-companies/{ticker}")
    MassiveRelatedCompaniesResponseDto fetchRelatedCompanies(@PathParam("ticker") @NonNull String ticker);

    @GET
    @Path("/v1/indicators/sma/{ticker}")
    MassiveIndicatorsResponseDto fetchSmaIndicators(@PathParam("ticker") @NonNull String ticker, @BeanParam MassiveTickerIndicatorRequestParamDto massiveTickerIndicatorRequestParamDto);

    @GET
    @Path("/v1/indicators/ema/{ticker}")
    MassiveIndicatorsResponseDto fetchEmaIndicators(@PathParam("ticker") @NonNull String ticker, @BeanParam MassiveTickerIndicatorRequestParamDto massiveTickerIndicatorRequestParamDto);

    @GET
    @Path("/v1/indicators/rsi/{ticker}")
    MassiveIndicatorsResponseDto fetchRsiIndicators(@PathParam("ticker") @NonNull String ticker, @BeanParam MassiveTickerIndicatorRequestParamDto massiveTickerIndicatorRequestParamDto);

    @GET
    @Path("/v1/indicators/macd/{ticker}")
    MassiveMacdResponseDto fetchMacdIndicators(@PathParam("ticker") @NonNull String ticker, @BeanParam MassiveTickerMacdRequestParamDto massiveTickerMacdRequestParamDto);

    @GET
    @Path("/v2/aggs/ticker/{ticker}/range/{multiplier}/{timespan}/{from}/{to}")
    MassiveAggregatesResponseDto fetchCustomBars(@PathParam("ticker") @NonNull String ticker,
                                                 @PathParam("multiplier") int multiplier,
                                                 @PathParam("timespan") @NonNull TimeSpan timeSpan,
                                                 @PathParam("from") @NonNull String from,
                                                 @PathParam("to") @NonNull String to,
                                                 @BeanParam MassiveCustomBarsRequestParamDto massiveCustomBarsRequestParamDto);

    @GET
    @Path("/v2/aggs/ticker/{ticker}/prev")
    MassiveAggregatesResponseDto fetchPreviousDayBar(@PathParam("ticker") @NonNull String ticker, @QueryParam("adjusted") boolean adjusted);

    @GET
    @Path("/v1/open-close/{ticker}/{date}")
    MassiveDailyOpenCloseResponseDto fetchDailyOpenClose(@PathParam("ticker") @NonNull String ticker,
                                                         @PathParam("date") @NonNull String date,
                                                         @QueryParam("adjusted") boolean adjusted);

    @GET
    @Path("/v2/aggs/grouped/locale/us/market/stocks/{date}")
    MassiveAggregatesResponseDto fetchGroupedDailyBars(@PathParam("date") @NonNull String date,
                                                       @QueryParam("adjusted") boolean adjusted,
                                                       @QueryParam("include_otc") boolean includeOtc);

    @GET
    @Path("/v3/reference/exchanges")
    MassiveExchangesResponseDto fetchExchanges(@QueryParam("asset_class") String assetClass, @QueryParam("locale") String locale);

    @GET
    @Path("/v1/marketstatus/now")
    MassiveMarketStatusResponseDto fetchMarketStatus();

    @GET
    @Path("/v1/marketstatus/upcoming")
    List<MassiveMarketHolidayDto> fetchMarketHolidays();

    @GET
    @Path("/stocks/v1/splits")
    MassiveSplitsResponseDto fetchSplits(@BeanParam MassiveSplitsRequestParamDto massiveSplitsRequestParamDto);

    @GET
    @Path("/stocks/v1/dividends")
    MassiveDividendsResponseDto fetchDividends(@BeanParam MassiveDividendsRequestParamDto massiveDividendsRequestParamDto);

    @GET
    @Path("/v2/reference/news")
    MassiveNewsResponseDto fetchNews(@BeanParam MassiveNewsRequestParamDto massiveNewsRequestParamDto);

    @GET
    @Path("/stocks/v1/short-interest")
    MassiveShortInterestResponseDto fetchShortInterest(@BeanParam MassiveShortInterestRequestParamDto massiveShortInterestRequestParamDto);

    @GET
    @Path("/stocks/v1/short-volume")
    MassiveShortVolumeResponseDto fetchShortVolume(@BeanParam MassiveShortVolumeRequestParamDto massiveShortVolumeRequestParamDto);

}
