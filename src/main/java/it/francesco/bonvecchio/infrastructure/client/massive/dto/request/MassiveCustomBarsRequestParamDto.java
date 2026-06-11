package it.francesco.bonvecchio.infrastructure.client.massive.dto.request;

import it.francesco.bonvecchio.shared.domain.Order;
import jakarta.ws.rs.QueryParam;

public class MassiveCustomBarsRequestParamDto {

    @QueryParam("adjusted")
    public boolean adjusted;

    @QueryParam("sort")
    public Order sort;

    @QueryParam("limit")
    public Integer limit;


    public boolean isAdjusted() {
        return adjusted;
    }

    public Order getSort() {
        return sort;
    }

    public Integer getLimit() {
        return limit;
    }
}
