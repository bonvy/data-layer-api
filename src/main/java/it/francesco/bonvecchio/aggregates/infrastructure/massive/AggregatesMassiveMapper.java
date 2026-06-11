package it.francesco.bonvecchio.aggregates.infrastructure.massive;

import it.francesco.bonvecchio.aggregates.domain.model.Bar;
import it.francesco.bonvecchio.aggregates.domain.model.BarsReport;
import it.francesco.bonvecchio.aggregates.domain.model.DailySummary;
import it.francesco.bonvecchio.aggregates.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveCustomBarsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveAggregatesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveDailyOpenCloseResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.Instant;
import java.time.LocalDate;

@Mapper(componentModel = "jakarta")
public interface AggregatesMassiveMapper {

    @Mapping(source = "results", target = "bars")
    BarsReport toBarsReport(MassiveAggregatesResponseDto dto);

    @Mapping(source = "timestamp", target = "timestamp", qualifiedByName = "mapLongToInstant")
    Bar toBar(MassiveAggregatesResponseDto.BarDto dto);

    DailySummary toDailySummary(MassiveDailyOpenCloseResponseDto dto);

    MassiveCustomBarsRequestParamDto toMassiveCustomBarsRequestParamDto(RetrieveCustomBars retrieveCustomBars);

    @Named("mapLongToInstant")
    default Instant mapLongToInstant(long timestamp) {
        return Instant.ofEpochMilli(timestamp);
    }

    default LocalDate mapLocalDate(String date) {
        return date == null ? null : LocalDate.parse(date);
    }
}
