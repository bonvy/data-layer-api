package it.francesco.bonvecchio.tickers.domain.model;

import it.francesco.bonvecchio.shared.domain.Market;

public record SearchTickers(String ticker,
                            String search,
                            Market market,
                            String type,
                            boolean active) {
}
