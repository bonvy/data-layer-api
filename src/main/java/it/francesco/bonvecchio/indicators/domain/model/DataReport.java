package it.francesco.bonvecchio.indicators.domain.model;


import java.util.List;

public record DataReport(
        List<StockAggregate> aggregates,
        List<IndicatorValue> values
) {
}
