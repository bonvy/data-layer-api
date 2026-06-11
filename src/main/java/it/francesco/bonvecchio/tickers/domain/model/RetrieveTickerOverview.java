package it.francesco.bonvecchio.tickers.domain.model;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.time.LocalDate;

public record RetrieveTickerOverview(@NonNull String ticker,
                                     @Nullable LocalDate date) {
}
