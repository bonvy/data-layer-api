package it.francesco.bonvecchio.market.domain.model;

import org.jspecify.annotations.Nullable;

public record RetrieveExchanges(@Nullable String assetClass,
                                @Nullable String locale) {
}
