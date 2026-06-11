package it.francesco.bonvecchio.infrastructure.client.massive.dto.request;

import jakarta.ws.rs.QueryParam;

public class MassiveShortVolumeRequestParamDto {

    @QueryParam("ticker")
    public String ticker;

    @QueryParam("date")
    public String date;

    @QueryParam("short_volume_ratio")
    public Double shortVolumeRatio;

    @QueryParam("limit")
    public Integer limit;

    @QueryParam("sort")
    public String sort;

    public String getTicker() {
        return ticker;
    }

    public String getDate() {
        return date;
    }

    public Double getShortVolumeRatio() {
        return shortVolumeRatio;
    }

    public Integer getLimit() {
        return limit;
    }

    public String getSort() {
        return sort;
    }
}
