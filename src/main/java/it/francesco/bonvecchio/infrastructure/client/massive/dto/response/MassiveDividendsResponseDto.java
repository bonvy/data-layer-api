package it.francesco.bonvecchio.infrastructure.client.massive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.List;

public record MassiveDividendsResponseDto(
        @JsonProperty("next_url") String nextUrl,
        @JsonProperty("request_id") String requestId,
        List<DividendDto> results,
        String status
) {
    public record DividendDto(
            String id,
            String ticker,
            @JsonProperty("cash_amount") BigDecimal cashAmount,
            String currency,
            @JsonProperty("declaration_date") String declarationDate,
            @JsonProperty("distribution_type") String distributionType,
            @JsonProperty("ex_dividend_date") String exDividendDate,
            Integer frequency,
            @JsonProperty("pay_date") String payDate,
            @JsonProperty("record_date") String recordDate,
            @JsonProperty("split_adjusted_cash_amount") BigDecimal splitAdjustedCashAmount,
            @JsonProperty("historical_adjustment_factor") BigDecimal historicalAdjustmentFactor
    ) {}
}
