package it.francesco.bonvecchio.api.client.com.massive.models.dto.request;

import it.francesco.bonvecchio.core.utils.order.Order;
import it.francesco.bonvecchio.core.utils.seriesType.SeriesType;
import it.francesco.bonvecchio.core.utils.timespan.TimeSpan;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public record MassiveTickerIndicatorRequestParamDto(@PathParam("ticker") @NonNull String ticker,
                                                    @QueryParam("timespan") @Nullable TimeSpan timeSpan,
                                                    @QueryParam("adjusted") boolean adjusted,
                                                    @QueryParam("window") @Nullable Integer window,
                                                    @QueryParam("series_type") SeriesType seriesType,
                                                    @QueryParam("expand_underlying") boolean  expandUnderlying,
                                                    @QueryParam("order") Order order,
                                                    @QueryParam("limit") int limit) {
}
