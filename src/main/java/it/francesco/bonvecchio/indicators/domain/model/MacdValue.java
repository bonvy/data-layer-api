package it.francesco.bonvecchio.indicators.domain.model;


import java.math.BigDecimal;
import java.time.Instant;

public record MacdValue(Instant timestamp,
                        BigDecimal value,
                        BigDecimal signal,
                        BigDecimal histogram
) {
}
