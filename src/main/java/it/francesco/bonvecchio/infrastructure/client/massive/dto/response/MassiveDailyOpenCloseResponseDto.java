package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import java.math.BigDecimal;


public record MassiveDailyOpenCloseResponseDto(
        String status,
        String from,
        String symbol,
        BigDecimal open,
        BigDecimal high,
        BigDecimal low,
        BigDecimal close,
        Double volume,
        BigDecimal afterHours,
        BigDecimal preMarket,
        Boolean otc
) {}
