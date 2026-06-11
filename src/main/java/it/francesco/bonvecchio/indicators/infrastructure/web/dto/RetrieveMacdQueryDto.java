package it.francesco.bonvecchio.indicators.infrastructure.web.dto;

import it.francesco.bonvecchio.shared.domain.Order;
import it.francesco.bonvecchio.shared.domain.SeriesType;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import jakarta.ws.rs.QueryParam;

public class RetrieveMacdQueryDto {
    @QueryParam("timeSpan")
    private TimeSpan timeSpan;

    @QueryParam("adjusted")
    private boolean adjusted;

    @QueryParam("shortWindow")
    private Integer shortWindow;

    @QueryParam("longWindow")
    private Integer longWindow;

    @QueryParam("signalWindow")
    private Integer signalWindow;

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

    public Integer getShortWindow() {
        return shortWindow;
    }

    public void setShortWindow(Integer shortWindow) {
        this.shortWindow = shortWindow;
    }

    public Integer getLongWindow() {
        return longWindow;
    }

    public void setLongWindow(Integer longWindow) {
        this.longWindow = longWindow;
    }

    public Integer getSignalWindow() {
        return signalWindow;
    }

    public void setSignalWindow(Integer signalWindow) {
        this.signalWindow = signalWindow;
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
