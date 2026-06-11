package it.francesco.bonvecchio.infrastructure.client.massive.dto.request;

import it.francesco.bonvecchio.shared.domain.Order;
import jakarta.ws.rs.QueryParam;

public class MassiveNewsRequestParamDto {

    @QueryParam("ticker")
    public String ticker;

    @QueryParam("published_utc")
    public String publishedUtc;

    @QueryParam("order")
    public Order order;

    @QueryParam("limit")
    public Integer limit;

    @QueryParam("sort")
    public String sort;

    public String getTicker() {
        return ticker;
    }

    public String getPublishedUtc() {
        return publishedUtc;
    }

    public Order getOrder() {
        return order;
    }

    public Integer getLimit() {
        return limit;
    }

    public String getSort() {
        return sort;
    }
}
