package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import java.util.Map;

public record MassiveMarketStatusResponseDto(
        boolean afterHours,
        boolean earlyHours,
        String market,
        String serverTime,
        CurrenciesDto currencies,
        ExchangesDto exchanges,
        Map<String, String> indicesGroups
) {
    public record CurrenciesDto(String crypto, String fx) {}

    public record ExchangesDto(String nasdaq, String nyse, String otc) {}
}
