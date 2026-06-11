package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record MassiveShortInterestResponseDto(
        @JsonProperty("next_url") String nextUrl,
        @JsonProperty("request_id") String requestId,
        List<ShortInterestDto> results,
        String status
) {
    public record ShortInterestDto(
            String ticker,
            @JsonProperty("short_interest") Long shortInterest,
            @JsonProperty("avg_daily_volume") Long avgDailyVolume,
            @JsonProperty("days_to_cover") Double daysToCover,
            @JsonProperty("settlement_date") String settlementDate
    ) {}
}
