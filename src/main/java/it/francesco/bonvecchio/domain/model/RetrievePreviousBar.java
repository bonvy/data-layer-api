package it.francesco.bonvecchio.domain.model;

import org.jspecify.annotations.NonNull;

public record RetrievePreviousBar(@NonNull String ticker,
                                  boolean adjusted) {
}
