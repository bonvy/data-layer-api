package it.francesco.bonvecchio.tickers.domain.model;

public record TickerType(
        String assetClass,
        String code,
        String description,
        String locale
) {
}
