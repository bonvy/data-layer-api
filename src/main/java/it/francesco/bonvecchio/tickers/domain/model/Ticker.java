package it.francesco.bonvecchio.tickers.domain.model;

import it.francesco.bonvecchio.shared.domain.Market;

public record Ticker(
        boolean active,
        String cik,
        String currencyName,
        String lastUpdatedUtc,
        String locale,
        Market market,
        String name,
        String primaryExchange,
        String ticker,
        String type
) {}