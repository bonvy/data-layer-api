package it.francesco.bonvecchio.domain.model;

import it.francesco.bonvecchio.domain.model.Order;
import it.francesco.bonvecchio.domain.model.SeriesType;
import it.francesco.bonvecchio.domain.model.TimeSpan;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public record RetrieveMacdIndicators(@NonNull String ticker,
                                     @Nullable TimeSpan timeSpan,
                                     boolean adjusted,
                                     @Nullable Integer shortWindow,
                                     @Nullable Integer longWindow,
                                     @Nullable Integer signalWindow,
                                     SeriesType seriesType,
                                     boolean expandUnderlying,
                                     Order order,
                                     int limit) {
}
