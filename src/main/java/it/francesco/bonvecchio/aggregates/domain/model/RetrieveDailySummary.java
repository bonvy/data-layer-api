package it.francesco.bonvecchio.aggregates.domain.model;

import org.jspecify.annotations.NonNull;

import java.time.LocalDate;

public record RetrieveDailySummary(@NonNull String ticker,
                                   @NonNull LocalDate date,
                                   boolean adjusted) {
}
