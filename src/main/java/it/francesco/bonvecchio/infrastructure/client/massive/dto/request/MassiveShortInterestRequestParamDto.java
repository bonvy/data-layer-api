package it.francesco.bonvecchio.infrastructure.client.massive.dto.request;

import jakarta.ws.rs.QueryParam;

public class MassiveShortInterestRequestParamDto {

    @QueryParam("ticker")
    public String ticker;

    @QueryParam("days_to_cover")
    public Double daysToCover;

    @QueryParam("settlement_date")
    public String settlementDate;

    @QueryParam("avg_daily_volume")
    public Long avgDailyVolume;

    @QueryParam("limit")
    public Integer limit;

    @QueryParam("sort")
    public String sort;

    public String getTicker() {
        return ticker;
    }

    public Double getDaysToCover() {
        return daysToCover;
    }

    public String getSettlementDate() {
        return settlementDate;
    }

    public Long getAvgDailyVolume() {
        return avgDailyVolume;
    }

    public Integer getLimit() {
        return limit;
    }

    public String getSort() {
        return sort;
    }
}
