package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import it.francesco.bonvecchio.shared.domain.AdjustmentType;

import java.math.BigDecimal;
import java.util.List;

public record MassiveSplitsResponseDto(
        @JsonProperty("next_url") String nextUrl,
        @JsonProperty("request_id") String requestId,
        List<SplitDto> results,
        String status
) {
    public record SplitDto(
            String id,
            String ticker,
            @JsonProperty("adjustment_type") AdjustmentType adjustmentType,
            @JsonProperty("execution_date") String executionDate,
            @JsonProperty("split_from") BigDecimal splitFrom,
            @JsonProperty("split_to") BigDecimal splitTo,
            @JsonProperty("historical_adjustment_factor") BigDecimal historicalAdjustmentFactor
    ) {}
}
