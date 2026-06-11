package it.francesco.bonvecchio.market.domain.model;

import java.util.Map;

public record MarketStatus(
        boolean afterHours,
        boolean earlyHours,
        String market,
        String serverTime,
        CurrenciesStatus currencies,
        ExchangesStatus exchanges,
        Map<String, String> indicesGroups
) {
    public record CurrenciesStatus(String crypto, String fx) {}

    public record ExchangesStatus(String nasdaq, String nyse, String otc) {}
}
