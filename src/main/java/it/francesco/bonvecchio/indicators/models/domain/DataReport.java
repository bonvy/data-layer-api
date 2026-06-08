package it.francesco.bonvecchio.indicators.models.domain;


import java.util.List;

public record DataReport(
        List<StockAggregate> aggregates,
        List<SmaValue> values
) {
}
