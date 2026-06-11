package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record MassiveExchangesResponseDto(
        int count,
        @JsonProperty("request_id") String requestId,
        List<ExchangeDto> results,
        String status
) {
    public record ExchangeDto(
            long id,
            String acronym,
            String name,
            String mic,
            @JsonProperty("operating_mic") String operatingMic,
            @JsonProperty("participant_id") String participantId,
            @JsonProperty("asset_class") String assetClass,
            String locale,
            String type,
            String url
    ) {}
}
