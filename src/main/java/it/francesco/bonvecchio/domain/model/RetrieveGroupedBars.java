package it.francesco.bonvecchio.domain.model;

import org.jspecify.annotations.NonNull;

import java.time.LocalDate;

public record RetrieveGroupedBars(@NonNull LocalDate date,
                                  boolean adjusted,
                                  boolean includeOtc) {
}
