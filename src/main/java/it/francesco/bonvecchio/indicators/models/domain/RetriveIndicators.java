package it.francesco.bonvecchio.indicators.models.domain;

import it.francesco.bonvecchio.core.utils.order.Order;
import it.francesco.bonvecchio.core.utils.seriesType.SeriesType;
import it.francesco.bonvecchio.core.utils.timespan.TimeSpan;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public record RetriveIndicators(@NonNull String ticker,
                                @Nullable TimeSpan timeSpan,
                                boolean adjusted,
                                @Nullable Integer window,
                                SeriesType seriesType,
                                boolean expandUnderlying,
                                Order order,
                                int limit) {
}
