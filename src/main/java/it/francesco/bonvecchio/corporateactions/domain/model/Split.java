package it.francesco.bonvecchio.corporateactions.domain.model;

import it.francesco.bonvecchio.shared.domain.AdjustmentType;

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
