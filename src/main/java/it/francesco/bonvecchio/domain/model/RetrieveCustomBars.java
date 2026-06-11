package it.francesco.bonvecchio.domain.model;

import it.francesco.bonvecchio.domain.model.Order;
import it.francesco.bonvecchio.domain.model.TimeSpan;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.time.LocalDate;

public record RetrieveCustomBars(@NonNull String ticker,
                                 int multiplier,
                                 @NonNull TimeSpan timeSpan,
                                 @NonNull LocalDate from,
                                 @NonNull LocalDate to,
                                 boolean adjusted,
                                 @Nullable Order sort,
                                 @Nullable Integer limit) {
}
