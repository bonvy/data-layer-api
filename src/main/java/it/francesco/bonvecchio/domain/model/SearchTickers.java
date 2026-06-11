package it.francesco.bonvecchio.domain.model;

import it.francesco.bonvecchio.domain.model.Market;

public record SearchTickers(String ticker,
                            String search,
                            Market market,
                            String type,
                            boolean active) {
}
