package it.francesco.bonvecchio.domain.model;

import it.francesco.bonvecchio.domain.model.Order;
import it.francesco.bonvecchio.domain.model.SeriesType;
import it.francesco.bonvecchio.domain.model.TimeSpan;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public record RetrieveIndicators(@NonNull String ticker,
                                @Nullable TimeSpan timeSpan,
                                boolean adjusted,
                                @Nullable Integer window,
                                SeriesType seriesType,
                                boolean expandUnderlying,
                                Order order,
                                int limit) {
}
