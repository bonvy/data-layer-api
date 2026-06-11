package it.francesco.bonvecchio.corporateactions.domain.model;

import org.jspecify.annotations.Nullable;

import java.time.LocalDate;

public record RetrieveDividends(@Nullable String ticker,
                                @Nullable LocalDate exDividendDate,
                                @Nullable Integer frequency,
                                @Nullable String distributionType,
                                @Nullable Integer limit,
                                @Nullable String sort) {
}
