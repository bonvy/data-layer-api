package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record MassiveShortVolumeResponseDto(
        @JsonProperty("next_url") String nextUrl,
        @JsonProperty("request_id") String requestId,
        List<ShortVolumeDto> results,
        String status
) {
    public record ShortVolumeDto(
            String ticker,
            String date,
            @JsonProperty("short_volume") Long shortVolume,
            @JsonProperty("total_volume") Long totalVolume,
            @JsonProperty("short_volume_ratio") Double shortVolumeRatio,
            @JsonProperty("adf_short_volume") Long adfShortVolume,
            @JsonProperty("adf_short_volume_exempt") Long adfShortVolumeExempt,
            @JsonProperty("nasdaq_carteret_short_volume") Long nasdaqCarteretShortVolume,
            @JsonProperty("nasdaq_carteret_short_volume_exempt") Long nasdaqCarteretShortVolumeExempt,
            @JsonProperty("nasdaq_chicago_short_volume") Long nasdaqChicagoShortVolume,
            @JsonProperty("nasdaq_chicago_short_volume_exempt") Long nasdaqChicagoShortVolumeExempt,
            @JsonProperty("nyse_short_volume") Long nyseShortVolume,
            @JsonProperty("nyse_short_volume_exempt") Long nyseShortVolumeExempt,
            @JsonProperty("exempt_volume") Long exemptVolume,
            @JsonProperty("non_exempt_volume") Long nonExemptVolume
    ) {}
}
