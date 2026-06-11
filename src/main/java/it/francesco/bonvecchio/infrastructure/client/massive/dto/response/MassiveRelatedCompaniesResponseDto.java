package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record MassiveRelatedCompaniesResponseDto(
        @JsonProperty("request_id") String requestId,
        List<RelatedCompanyDto> results,
        String status,
        String ticker
) {
    public record RelatedCompanyDto(String ticker) {}
}
