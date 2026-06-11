package it.francesco.bonvecchio.fundamentals.infrastructure.massive;

import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortInterest;
import it.francesco.bonvecchio.fundamentals.domain.model.RetrieveShortVolume;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveShortInterestResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveShortVolumeResponseDto;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class FundamentalsMassiveMapperTest {

    private final FundamentalsMassiveMapper mapper = new FundamentalsMassiveMapperImpl();

    @Test
    void to_short_interests_maps_all_fields() {
        var shortInterestDto = new MassiveShortInterestResponseDto.ShortInterestDto(
                "AAPL", 120_000_000L, 50_000_000L, 2.4, "2026-05-29");

        var shortInterests = mapper.toShortInterests(List.of(shortInterestDto));

        assertThat(shortInterests).hasSize(1);
        var shortInterest = shortInterests.getFirst();
        assertThat(shortInterest.ticker()).isEqualTo("AAPL");
        assertThat(shortInterest.shortInterest()).isEqualTo(120_000_000L);
        assertThat(shortInterest.avgDailyVolume()).isEqualTo(50_000_000L);
        assertThat(shortInterest.daysToCover()).isEqualTo(2.4);
        assertThat(shortInterest.settlementDate()).isEqualTo(LocalDate.of(2026, 5, 29));
    }

    @Test
    void to_short_volumes_maps_all_fields() {
        var shortVolumeDto = new MassiveShortVolumeResponseDto.ShortVolumeDto(
                "AAPL", "2026-06-01", 20_000_000L, 50_000_000L, 0.4,
                1_000_000L, 100_000L, 2_000_000L, 200_000L,
                3_000_000L, 300_000L, 4_000_000L, 400_000L,
                1_000_000L, 19_000_000L);

        var shortVolumes = mapper.toShortVolumes(List.of(shortVolumeDto));

        assertThat(shortVolumes).hasSize(1);
        var shortVolume = shortVolumes.getFirst();
        assertThat(shortVolume.ticker()).isEqualTo("AAPL");
        assertThat(shortVolume.date()).isEqualTo(LocalDate.of(2026, 6, 1));
        assertThat(shortVolume.shortVolume()).isEqualTo(20_000_000L);
        assertThat(shortVolume.totalVolume()).isEqualTo(50_000_000L);
        assertThat(shortVolume.shortVolumeRatio()).isEqualTo(0.4);
        assertThat(shortVolume.adfShortVolume()).isEqualTo(1_000_000L);
        assertThat(shortVolume.adfShortVolumeExempt()).isEqualTo(100_000L);
        assertThat(shortVolume.nasdaqCarteretShortVolume()).isEqualTo(2_000_000L);
        assertThat(shortVolume.nasdaqCarteretShortVolumeExempt()).isEqualTo(200_000L);
        assertThat(shortVolume.nasdaqChicagoShortVolume()).isEqualTo(3_000_000L);
        assertThat(shortVolume.nasdaqChicagoShortVolumeExempt()).isEqualTo(300_000L);
        assertThat(shortVolume.nyseShortVolume()).isEqualTo(4_000_000L);
        assertThat(shortVolume.nyseShortVolumeExempt()).isEqualTo(400_000L);
        assertThat(shortVolume.exemptVolume()).isEqualTo(1_000_000L);
        assertThat(shortVolume.nonExemptVolume()).isEqualTo(19_000_000L);
    }

    @Test
    void to_massive_short_interest_request_param_dto_maps_query_fields() {
        var retrieveShortInterest = new RetrieveShortInterest("AAPL", 2.5,
                LocalDate.of(2026, 5, 29), 50_000_000L, 10, "ticker.asc");

        var dto = mapper.toMassiveShortInterestRequestParamDto(retrieveShortInterest);

        assertThat(dto.getTicker()).isEqualTo("AAPL");
        assertThat(dto.getDaysToCover()).isEqualTo(2.5);
        assertThat(dto.getSettlementDate()).isEqualTo("2026-05-29");
        assertThat(dto.getAvgDailyVolume()).isEqualTo(50_000_000L);
        assertThat(dto.getLimit()).isEqualTo(10);
        assertThat(dto.getSort()).isEqualTo("ticker.asc");
    }

    @Test
    void to_massive_short_volume_request_param_dto_maps_query_fields() {
        var retrieveShortVolume = new RetrieveShortVolume("AAPL", LocalDate.of(2026, 6, 1),
                0.4, 10, "date.desc");

        var dto = mapper.toMassiveShortVolumeRequestParamDto(retrieveShortVolume);

        assertThat(dto.getTicker()).isEqualTo("AAPL");
        assertThat(dto.getDate()).isEqualTo("2026-06-01");
        assertThat(dto.getShortVolumeRatio()).isEqualTo(0.4);
        assertThat(dto.getLimit()).isEqualTo(10);
        assertThat(dto.getSort()).isEqualTo("date.desc");
    }

    @Test
    void map_local_date_parses_iso_date_and_handles_null() {
        assertThat(mapper.mapLocalDate("2026-06-01")).isEqualTo(LocalDate.of(2026, 6, 1));
        assertThat(mapper.mapLocalDate(null)).isNull();
    }
}
