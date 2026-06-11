package it.francesco.bonvecchio.infrastructure.web.dto;

import it.francesco.bonvecchio.domain.model.Market;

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
