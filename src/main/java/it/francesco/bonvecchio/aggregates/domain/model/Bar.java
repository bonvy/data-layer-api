package it.francesco.bonvecchio.aggregates.domain.model;


import java.math.BigDecimal;
import java.time.Instant;

public record Bar(
        String ticker,
        Double volume,
        BigDecimal volumeWeightedAveragePrice,
        BigDecimal open,
        BigDecimal close,
        BigDecimal high,
        BigDecimal low,
        Instant timestamp,
        Long transactions,
        Boolean otc
) {
}
