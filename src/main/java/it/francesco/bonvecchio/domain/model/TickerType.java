package it.francesco.bonvecchio.domain.model;

public record TickerType(
        String assetClass,
        String code,
        String description,
        String locale
) {
}
