package it.francesco.bonvecchio.fundamentals.domain.model;

import org.jspecify.annotations.Nullable;

import java.time.LocalDate;

public record RetrieveShortVolume(@Nullable String ticker,
                                  @Nullable LocalDate date,
                                  @Nullable Double shortVolumeRatio,
                                  @Nullable Integer limit,
                                  @Nullable String sort) {
}
