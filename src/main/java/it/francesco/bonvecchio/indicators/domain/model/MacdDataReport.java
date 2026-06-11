package it.francesco.bonvecchio.indicators.domain.model;


import java.util.List;

public record MacdDataReport(
        List<StockAggregate> aggregates,
        List<MacdValue> values
) {
}
