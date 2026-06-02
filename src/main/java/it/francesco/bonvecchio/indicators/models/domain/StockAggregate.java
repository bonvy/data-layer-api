package it.francesco.bonvecchio.indicators.models.domain;


import java.math.BigDecimal;
import java.time.Instant;

public record StockAggregate(
        String ticker,
        Double volume,
        BigDecimal volumeWeightedAveragePrice,
        BigDecimal open,
        BigDecimal close,
        BigDecimal high,
        BigDecimal low,
        Instant timestamp,
        Long transactions
) {
    // Getter e Setter standard

}