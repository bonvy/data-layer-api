package it.francesco.bonvecchio.api.client.com.massive.models.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;


public record MassiveIndicatorsResponseResponseDto(
        @JsonProperty("results") Results results,
        @JsonProperty("status") String status,
        @JsonProperty("request_id") String requestId,
        @JsonProperty("next_url") String nextUrl
) {
    public record Results(
            @JsonProperty("underlying") UnderlyingData underlying,
            @JsonProperty("values") List<IndicatorValue> values
    ) {}


    public record UnderlyingData(
            @JsonProperty("aggregates") List<Aggregate> aggregates,
            @JsonProperty("url") String url
    ) {}


    public record Aggregate(
            @JsonProperty("T") String ticker,
            @JsonProperty("v") BigDecimal volume,
            @JsonProperty("vw") BigDecimal volumeWeightedAveragePrice,
            @JsonProperty("o") BigDecimal open,
            @JsonProperty("c") BigDecimal close,
            @JsonProperty("h") BigDecimal high,
            @JsonProperty("l") BigDecimal low,
            @JsonProperty("t") long timestamp,
            @JsonProperty("n") long transactions
    ) {}


    public record IndicatorValue(
            @JsonProperty("timestamp") long timestamp,
            @JsonProperty("value") BigDecimal value
    ) {}
}


