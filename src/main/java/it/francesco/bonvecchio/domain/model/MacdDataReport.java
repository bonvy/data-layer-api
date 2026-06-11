package it.francesco.bonvecchio.domain.model;


import java.util.List;

public record MacdDataReport(
        List<StockAggregate> aggregates,
        List<MacdValue> values
) {
}
