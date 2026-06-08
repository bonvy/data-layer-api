package it.francesco.bonvecchio.api.client.com.massive.models.dto.request;

import it.francesco.bonvecchio.core.utils.order.Order;
import it.francesco.bonvecchio.core.utils.seriesType.SeriesType;
import it.francesco.bonvecchio.core.utils.timespan.TimeSpan;
import jakarta.ws.rs.QueryParam;

public class MassiveTickerIndicatorRequestParamDto {

    @QueryParam("timespan")

    public TimeSpan timeSpan;

    @QueryParam("adjusted")

    public boolean adjusted;

    @QueryParam("window")

    public Integer window;

    @QueryParam("series_type")

    public SeriesType seriesType;

    @QueryParam("expand_underlying")

    public boolean expandUnderlying;

    @QueryParam("order")

    public Order order;

    @QueryParam("limit")

    public int limit;


    public TimeSpan getTimeSpan() {
        return timeSpan;
    }

    public boolean isAdjusted() {
        return adjusted;
    }

    public Integer getWindow() {
        return window;
    }

    public SeriesType getSeriesType() {
        return seriesType;
    }

    public boolean isExpandUnderlying() {
        return expandUnderlying;
    }

    public Order getOrder() {
        return order;
    }

    public int getLimit() {
        return limit;
    }
}