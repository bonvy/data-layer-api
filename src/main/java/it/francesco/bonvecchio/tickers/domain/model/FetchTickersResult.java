package it.francesco.bonvecchio.tickers.domain.model;

import java.util.List;

public sealed interface FetchTickersResult {

    record BadRequest(SearchTickers searchTickers) implements FetchTickersResult {}
    record Found(List<Ticker> tickers) implements FetchTickersResult {}

}
