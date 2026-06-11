package it.francesco.bonvecchio.infrastructure.client.massive.dto.request;

import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.SeriesType;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import jakarta.ws.rs.QueryParam;

public class MassiveTickerMacdRequestParamDto {

    @QueryParam("timespan")
    public TimeSpan timeSpan;

    @QueryParam("adjusted")
    public boolean adjusted;

    @QueryParam("short_window")
    public Integer shortWindow;

    @QueryParam("long_window")
    public Integer longWindow;

    @QueryParam("signal_window")
    public Integer signalWindow;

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

    public Integer getShortWindow() {
        return shortWindow;
    }

    public Integer getLongWindow() {
        return longWindow;
    }

    public Integer getSignalWindow() {
        return signalWindow;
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
