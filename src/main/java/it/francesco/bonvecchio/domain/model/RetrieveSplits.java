package it.francesco.bonvecchio.domain.model;

import it.francesco.bonvecchio.domain.model.AdjustmentType;
import org.jspecify.annotations.Nullable;

import java.time.LocalDate;

public record RetrieveSplits(@Nullable String ticker,
                             @Nullable LocalDate executionDate,
                             @Nullable AdjustmentType adjustmentType,
                             @Nullable Integer limit,
                             @Nullable String sort) {
}
