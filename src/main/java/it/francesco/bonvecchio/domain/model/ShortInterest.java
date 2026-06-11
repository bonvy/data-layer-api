package it.francesco.bonvecchio.domain.model;

import java.time.LocalDate;

public record ShortInterest(
        String ticker,
        Long shortInterest,
        Long avgDailyVolume,
        Double daysToCover,
        LocalDate settlementDate
) {
}
