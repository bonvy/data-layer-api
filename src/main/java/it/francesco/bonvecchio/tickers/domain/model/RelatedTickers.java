package it.francesco.bonvecchio.tickers.domain.model;

import java.util.List;

public record RelatedTickers(
        String ticker,
        List<String> related
) {
}
