package it.francesco.bonvecchio.fundamentals.domain.model;

import org.jspecify.annotations.Nullable;

import java.time.LocalDate;

public record RetrieveShortInterest(@Nullable String ticker,
                                    @Nullable Double daysToCover,
                                    @Nullable LocalDate settlementDate,
                                    @Nullable Long avgDailyVolume,
                                    @Nullable Integer limit,
                                    @Nullable String sort) {
}
