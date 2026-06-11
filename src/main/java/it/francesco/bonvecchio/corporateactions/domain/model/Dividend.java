package it.francesco.bonvecchio.corporateactions.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Dividend(
        String id,
        String ticker,
        BigDecimal cashAmount,
        String currency,
        LocalDate declarationDate,
        String distributionType,
        LocalDate exDividendDate,
        Integer frequency,
        LocalDate payDate,
        LocalDate recordDate,
        BigDecimal splitAdjustedCashAmount,
        BigDecimal historicalAdjustmentFactor
) {
}
