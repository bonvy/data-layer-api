package it.francesco.bonvecchio.aggregates.domain.model;


import java.math.BigDecimal;
import java.time.LocalDate;

public record DailySummary(
        String symbol,
        LocalDate from,
        BigDecimal open,
        BigDecimal high,
        BigDecimal low,
        BigDecimal close,
        Double volume,
        BigDecimal afterHours,
        BigDecimal preMarket,
        Boolean otc
) {
}
