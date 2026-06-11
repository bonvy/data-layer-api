package it.francesco.bonvecchio.aggregates.domain.model;


import java.util.List;

public record BarsReport(
        String ticker,
        int queryCount,
        int resultsCount,
        boolean adjusted,
        List<Bar> bars
) {
}
