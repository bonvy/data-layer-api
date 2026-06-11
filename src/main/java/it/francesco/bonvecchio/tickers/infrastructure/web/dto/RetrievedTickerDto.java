package it.francesco.bonvecchio.tickers.infrastructure.web.dto;

import it.francesco.bonvecchio.shared.domain.Market;

public record RetrievedTickerDto(boolean active,
                                String cik,
                                String currencyName,
                                String lastUpdatedUtc,
                                String locale,
                                Market market,
                                String name,
                                String primaryExchange,
                                String ticker,
                                String type) {
}
