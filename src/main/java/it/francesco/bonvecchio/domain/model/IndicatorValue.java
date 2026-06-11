package it.francesco.bonvecchio.domain.model;


import java.math.BigDecimal;
import java.time.Instant;

public record IndicatorValue(Instant timestamp,
                             BigDecimal value
) {
}
