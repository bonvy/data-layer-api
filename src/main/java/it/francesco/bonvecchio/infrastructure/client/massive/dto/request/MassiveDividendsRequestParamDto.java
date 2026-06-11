package it.francesco.bonvecchio.infrastructure.client.massive.dto.request;

import jakarta.ws.rs.QueryParam;

public class MassiveDividendsRequestParamDto {

    @QueryParam("ticker")
    public String ticker;

    @QueryParam("ex_dividend_date")
    public String exDividendDate;

    @QueryParam("frequency")
    public Integer frequency;

    @QueryParam("distribution_type")
    public String distributionType;

    @QueryParam("limit")
    public Integer limit;

    @QueryParam("sort")
    public String sort;

    public String getTicker() {
        return ticker;
    }

    public String getExDividendDate() {
        return exDividendDate;
    }

    public Integer getFrequency() {
        return frequency;
    }

    public String getDistributionType() {
        return distributionType;
    }

    public Integer getLimit() {
        return limit;
    }

    public String getSort() {
        return sort;
    }
}
