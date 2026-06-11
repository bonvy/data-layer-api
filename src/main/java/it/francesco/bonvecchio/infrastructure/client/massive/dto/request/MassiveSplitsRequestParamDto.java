package it.francesco.bonvecchio.infrastructure.client.massive.dto.request;

import it.francesco.bonvecchio.shared.domain.AdjustmentType;
import jakarta.ws.rs.QueryParam;

public class MassiveSplitsRequestParamDto {

    @QueryParam("ticker")
    public String ticker;

    @QueryParam("execution_date")
    public String executionDate;

    @QueryParam("adjustment_type")
    public AdjustmentType adjustmentType;

    @QueryParam("limit")
    public Integer limit;

    @QueryParam("sort")
    public String sort;

    public String getTicker() {
        return ticker;
    }

    public String getExecutionDate() {
        return executionDate;
    }

    public AdjustmentType getAdjustmentType() {
        return adjustmentType;
    }

    public Integer getLimit() {
        return limit;
    }

    public String getSort() {
        return sort;
    }
}
