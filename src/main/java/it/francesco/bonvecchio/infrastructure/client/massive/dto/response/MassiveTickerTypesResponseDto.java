package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record MassiveTickerTypesResponseDto(
        int count,
        @JsonProperty("request_id") String requestId,
        List<TickerTypeDto> results,
        String status
) {
    public record TickerTypeDto(
            @JsonProperty("asset_class") String assetClass,
            String code,
            String description,
            String locale
    ) {}
}
