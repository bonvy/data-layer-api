package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;


public record MassiveAggregatesResponseDto(
        String ticker,
        int queryCount,
        int resultsCount,
        boolean adjusted,
        List<BarDto> results,
        String status,
        @JsonProperty("request_id") String requestId,
        @JsonProperty("next_url") String nextUrl
) {
    public record BarDto(
            @JsonProperty("T") String ticker,
            @JsonProperty("v") Double volume,
            @JsonProperty("vw") BigDecimal volumeWeightedAveragePrice,
            @JsonProperty("o") BigDecimal open,
            @JsonProperty("c") BigDecimal close,
            @JsonProperty("h") BigDecimal high,
            @JsonProperty("l") BigDecimal low,
            @JsonProperty("t") long timestamp,
            @JsonProperty("n") Long transactions,
            @JsonProperty("otc") Boolean otc
    ) {}
}
