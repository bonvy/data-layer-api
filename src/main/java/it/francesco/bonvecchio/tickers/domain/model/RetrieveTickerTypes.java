package it.francesco.bonvecchio.tickers.domain.model;

import org.jspecify.annotations.Nullable;

public record RetrieveTickerTypes(@Nullable String assetClass,
                                  @Nullable String locale) {
}
