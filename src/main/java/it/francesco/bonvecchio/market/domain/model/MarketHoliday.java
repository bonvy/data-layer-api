package it.francesco.bonvecchio.market.domain.model;

import java.time.Instant;
import java.time.LocalDate;

public record MarketHoliday(
        LocalDate date,
        String exchange,
        String name,
        String status,
        Instant open,
        Instant close
) {
}
