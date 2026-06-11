package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MassiveTickerOverviewResponseDto(
        @JsonProperty("request_id") String requestId,
        TickerOverviewDto results,
        String status
) {
    public record TickerOverviewDto(
            boolean active,
            AddressDto address,
            BrandingDto branding,
            String cik,
            @JsonProperty("composite_figi") String compositeFigi,
            @JsonProperty("currency_name") String currencyName,
            @JsonProperty("delisted_utc") String delistedUtc,
            String description,
            @JsonProperty("homepage_url") String homepageUrl,
            @JsonProperty("list_date") String listDate,
            String locale,
            String market,
            @JsonProperty("market_cap") Double marketCap,
            String name,
            @JsonProperty("phone_number") String phoneNumber,
            @JsonProperty("primary_exchange") String primaryExchange,
            @JsonProperty("round_lot") Double roundLot,
            @JsonProperty("share_class_figi") String shareClassFigi,
            @JsonProperty("share_class_shares_outstanding") Long shareClassSharesOutstanding,
            @JsonProperty("sic_code") String sicCode,
            @JsonProperty("sic_description") String sicDescription,
            String ticker,
            @JsonProperty("ticker_root") String tickerRoot,
            @JsonProperty("ticker_suffix") String tickerSuffix,
            @JsonProperty("total_employees") Long totalEmployees,
            String type,
            @JsonProperty("weighted_shares_outstanding") Long weightedSharesOutstanding
    ) {}

    public record AddressDto(
            String address1,
            String city,
            @JsonProperty("postal_code") String postalCode,
            String state
    ) {}

    public record BrandingDto(
            @JsonProperty("icon_url") String iconUrl,
            @JsonProperty("logo_url") String logoUrl
    ) {}
}
