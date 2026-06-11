package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;


public record MassiveMacdResponseDto(
        @JsonProperty("results") Results results,
        @JsonProperty("status") String status,
        @JsonProperty("request_id") String requestId,
        @JsonProperty("next_url") String nextUrl
) {
    public record Results(
            @JsonProperty("underlying") MassiveIndicatorsResponseDto.UnderlyingData underlying,
            @JsonProperty("values") List<MacdValue> values
    ) {}


    public record MacdValue(
            @JsonProperty("timestamp") long timestamp,
            @JsonProperty("value") BigDecimal value,
            @JsonProperty("signal") BigDecimal signal,
            @JsonProperty("histogram") BigDecimal histogram
    ) {}
}
