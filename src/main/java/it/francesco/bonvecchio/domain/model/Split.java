package it.francesco.bonvecchio.domain.model;

import it.francesco.bonvecchio.domain.model.AdjustmentType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Split(
        String id,
        String ticker,
        AdjustmentType adjustmentType,
        LocalDate executionDate,
        BigDecimal splitFrom,
        BigDecimal splitTo,
        BigDecimal historicalAdjustmentFactor
) {
}
