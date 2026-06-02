package it.francesco.bonvecchio.indicators.models.domain;


import java.util.List;

public record SmaReport(
        List<StockAggregate> aggregates,
        List<SmaValue> smaValues
) {
}
