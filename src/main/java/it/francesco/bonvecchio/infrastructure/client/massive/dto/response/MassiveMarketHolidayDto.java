package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

public record MassiveMarketHolidayDto(
        String date,
        String exchange,
        String name,
        String status,
        String open,
        String close
) {}
