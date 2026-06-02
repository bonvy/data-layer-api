package it.francesco.bonvecchio.indicators.models.domain;


import java.math.BigDecimal;
import java.time.Instant;

public record SmaValue(Instant timestamp,
                       BigDecimal macdValue
) {
}