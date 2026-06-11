package it.francesco.bonvecchio.corporateactions.infrastructure.massive;

import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveDividends;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveSplits;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveDividendsResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveSplitsResponseDto;
import it.francesco.bonvecchio.shared.domain.AdjustmentType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CorporateActionsMassiveMapperTest {

    private final CorporateActionsMassiveMapper mapper = new CorporateActionsMassiveMapperImpl();

    @Test
    void to_splits_maps_all_fields() {
        var splitDto = new MassiveSplitsResponseDto.SplitDto("split-1", "AAPL",
                AdjustmentType.FORWARD_SPLIT, "2020-08-31", new BigDecimal("1"),
                new BigDecimal("4"), new BigDecimal("0.25"));

        var splits = mapper.toSplits(List.of(splitDto));

        assertThat(splits).hasSize(1);
        var split = splits.getFirst();
        assertThat(split.id()).isEqualTo("split-1");
        assertThat(split.ticker()).isEqualTo("AAPL");
        assertThat(split.adjustmentType()).isEqualTo(AdjustmentType.FORWARD_SPLIT);
        assertThat(split.executionDate()).isEqualTo(LocalDate.of(2020, 8, 31));
        assertThat(split.splitFrom()).isEqualByComparingTo("1");
        assertThat(split.splitTo()).isEqualByComparingTo("4");
        assertThat(split.historicalAdjustmentFactor()).isEqualByComparingTo("0.25");
    }

    @Test
    void to_dividends_maps_all_fields() {
        var dividendDto = new MassiveDividendsResponseDto.DividendDto("div-1", "AAPL",
                new BigDecimal("0.24"), "USD", "2026-01-29", "regular", "2026-02-10",
                4, "2026-02-13", "2026-02-10", new BigDecimal("0.24"), new BigDecimal("1"));

        var dividends = mapper.toDividends(List.of(dividendDto));

        assertThat(dividends).hasSize(1);
        var dividend = dividends.getFirst();
        assertThat(dividend.id()).isEqualTo("div-1");
        assertThat(dividend.ticker()).isEqualTo("AAPL");
        assertThat(dividend.cashAmount()).isEqualByComparingTo("0.24");
        assertThat(dividend.currency()).isEqualTo("USD");
        assertThat(dividend.declarationDate()).isEqualTo(LocalDate.of(2026, 1, 29));
        assertThat(dividend.distributionType()).isEqualTo("regular");
        assertThat(dividend.exDividendDate()).isEqualTo(LocalDate.of(2026, 2, 10));
        assertThat(dividend.frequency()).isEqualTo(4);
        assertThat(dividend.payDate()).isEqualTo(LocalDate.of(2026, 2, 13));
        assertThat(dividend.recordDate()).isEqualTo(LocalDate.of(2026, 2, 10));
        assertThat(dividend.splitAdjustedCashAmount()).isEqualByComparingTo("0.24");
        assertThat(dividend.historicalAdjustmentFactor()).isEqualByComparingTo("1");
    }

    @Test
    void to_massive_splits_request_param_dto_maps_query_fields() {
        var retrieveSplits = new RetrieveSplits("AAPL", LocalDate.of(2026, 1, 2),
                AdjustmentType.REVERSE_SPLIT, 50, "execution_date.desc");

        var dto = mapper.toMassiveSplitsRequestParamDto(retrieveSplits);

        assertThat(dto.getTicker()).isEqualTo("AAPL");
        assertThat(dto.getExecutionDate()).isEqualTo("2026-01-02");
        assertThat(dto.getAdjustmentType()).isEqualTo(AdjustmentType.REVERSE_SPLIT);
        assertThat(dto.getLimit()).isEqualTo(50);
        assertThat(dto.getSort()).isEqualTo("execution_date.desc");
    }

    @Test
    void to_massive_dividends_request_param_dto_maps_query_fields() {
        var retrieveDividends = new RetrieveDividends("AAPL", LocalDate.of(2026, 2, 10),
                4, "regular", 10, "ex_dividend_date.desc");

        var dto = mapper.toMassiveDividendsRequestParamDto(retrieveDividends);

        assertThat(dto.getTicker()).isEqualTo("AAPL");
        assertThat(dto.getExDividendDate()).isEqualTo("2026-02-10");
        assertThat(dto.getFrequency()).isEqualTo(4);
        assertThat(dto.getDistributionType()).isEqualTo("regular");
        assertThat(dto.getLimit()).isEqualTo(10);
        assertThat(dto.getSort()).isEqualTo("ex_dividend_date.desc");
    }

    @Test
    void map_local_date_parses_iso_date_and_handles_null() {
        assertThat(mapper.mapLocalDate("2026-01-02")).isEqualTo(LocalDate.of(2026, 1, 2));
        assertThat(mapper.mapLocalDate(null)).isNull();
    }

    @Test
    void map_date_formats_iso_date_and_handles_null() {
        assertThat(mapper.mapDate(LocalDate.of(2026, 1, 2))).isEqualTo("2026-01-02");
        assertThat(mapper.mapDate(null)).isNull();
    }
}
