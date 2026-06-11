package it.francesco.bonvecchio.tickers.domain.model;

import it.francesco.bonvecchio.shared.domain.Market;

import java.time.LocalDate;

public record TickerOverview(
        boolean active,
        Address address,
        Branding branding,
        String cik,
        String compositeFigi,
        String currencyName,
        String delistedUtc,
        String description,
        String homepageUrl,
        LocalDate listDate,
        String locale,
        Market market,
        Double marketCap,
        String name,
        String phoneNumber,
        String primaryExchange,
        Double roundLot,
        String shareClassFigi,
        Long shareClassSharesOutstanding,
        String sicCode,
        String sicDescription,
        String ticker,
        String tickerRoot,
        String tickerSuffix,
        Long totalEmployees,
        String type,
        Long weightedSharesOutstanding
) {
    public record Address(String address1, String city, String postalCode, String state) {}

    public record Branding(String iconUrl, String logoUrl) {}
}
