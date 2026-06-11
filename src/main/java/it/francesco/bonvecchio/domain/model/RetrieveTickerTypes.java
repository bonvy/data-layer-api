package it.francesco.bonvecchio.domain.model;

import org.jspecify.annotations.Nullable;

public record RetrieveTickerTypes(@Nullable String assetClass,
                                  @Nullable String locale) {
}
