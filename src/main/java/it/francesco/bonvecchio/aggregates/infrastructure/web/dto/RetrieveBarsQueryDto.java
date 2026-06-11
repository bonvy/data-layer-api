package it.francesco.bonvecchio.aggregates.infrastructure.web.dto;

import it.francesco.bonvecchio.shared.domain.Order;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.QueryParam;

public class RetrieveBarsQueryDto {

    @QueryParam("adjusted")
    @DefaultValue("true")
    private boolean adjusted;

    @QueryParam("sort")
    private Order sort;

    @QueryParam("limit")
    private Integer limit;

    public boolean isAdjusted() {
        return adjusted;
    }

    public void setAdjusted(boolean adjusted) {
        this.adjusted = adjusted;
    }

    public Order getSort() {
        return sort;
    }

    public void setSort(Order sort) {
        this.sort = sort;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }
}
