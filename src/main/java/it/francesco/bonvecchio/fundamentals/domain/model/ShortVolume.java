package it.francesco.bonvecchio.fundamentals.domain.model;

import java.time.LocalDate;

public record ShortVolume(
        String ticker,
        LocalDate date,
        Long shortVolume,
        Long totalVolume,
        Double shortVolumeRatio,
        Long adfShortVolume,
        Long adfShortVolumeExempt,
        Long nasdaqCarteretShortVolume,
        Long nasdaqCarteretShortVolumeExempt,
        Long nasdaqChicagoShortVolume,
        Long nasdaqChicagoShortVolumeExempt,
        Long nyseShortVolume,
        Long nyseShortVolumeExempt,
        Long exemptVolume,
        Long nonExemptVolume
) {
}
