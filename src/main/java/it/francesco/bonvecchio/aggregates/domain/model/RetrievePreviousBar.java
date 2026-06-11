package it.francesco.bonvecchio.aggregates.domain.model;

import org.jspecify.annotations.NonNull;

public record RetrievePreviousBar(@NonNull String ticker,
                                  boolean adjusted) {
}
