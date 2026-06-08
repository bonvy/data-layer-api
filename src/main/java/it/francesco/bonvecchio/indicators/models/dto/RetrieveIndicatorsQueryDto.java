package it.francesco.bonvecchio.indicators.models.dto;

import it.francesco.bonvecchio.core.utils.order.Order;
import it.francesco.bonvecchio.core.utils.seriesType.SeriesType;
import it.francesco.bonvecchio.core.utils.timespan.TimeSpan;
import jakarta.ws.rs.QueryParam;

public class RetrieveIndicatorsQueryDto {
    @QueryParam("timeSpan")
    private TimeSpan timeSpan;

    @QueryParam("adjusted")
    private boolean adjusted;

    @QueryParam("window")
    private Integer window;

    @QueryParam("seriesType")
    private SeriesType seriesType;

    @QueryParam("expandUnderlying")
    private boolean expandUnderlying;

    @QueryParam("order")
    private Order order;

    @QueryParam("limit")
    private int limit;


    public TimeSpan getTimeSpan() {
        return timeSpan;
    }

    public void setTimeSpan(TimeSpan timeSpan) {
        this.timeSpan = timeSpan;
    }

    public boolean isAdjusted() {
        return adjusted;
    }

    public void setAdjusted(boolean adjusted) {
        this.adjusted = adjusted;
    }

    public Integer getWindow() {
        return window;
    }

    public void setWindow(Integer window) {
        this.window = window;
    }

    public SeriesType getSeriesType() {
        return seriesType;
    }

    public void setSeriesType(SeriesType seriesType) {
        this.seriesType = seriesType;
    }

    public boolean isExpandUnderlying() {
        return expandUnderlying;
    }

    public void setExpandUnderlying(boolean expandUnderlying) {
        this.expandUnderlying = expandUnderlying;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }
}