package it.francesco.bonvecchio.indicators.domain.model;

import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.SeriesType;
import it.francesco.bonvecchio.shared.domain.TimeSpan;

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
