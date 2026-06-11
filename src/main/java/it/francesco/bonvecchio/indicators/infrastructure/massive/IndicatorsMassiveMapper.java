package it.francesco.bonvecchio.indicators.infrastructure.massive;

import it.francesco.bonvecchio.indicators.domain.model.DataReport;
import it.francesco.bonvecchio.indicators.domain.model.IndicatorValue;
import it.francesco.bonvecchio.indicators.domain.model.MacdDataReport;
import it.francesco.bonvecchio.indicators.domain.model.MacdValue;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveIndicators;
import it.francesco.bonvecchio.indicators.domain.model.RetrieveMacdIndicators;
import it.francesco.bonvecchio.indicators.domain.model.StockAggregate;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveTickerIndicatorRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveTickerMacdRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveIndicatorsResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMacdResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.Instant;

@Mapper(componentModel = "jakarta")
public interface IndicatorsMassiveMapper {

    @Mapping(source = "results.underlying.aggregates", target = "aggregates")
    @Mapping(source = "results.values", target = "values")
    DataReport toDomain(MassiveIndicatorsResponseDto dto);

    @Mapping(source = "timestamp", target = "timestamp", qualifiedByName = "mapLongToInstant")
    StockAggregate toStockAggregate(MassiveIndicatorsResponseDto.Aggregate dto);

    @Mapping(source = "timestamp", target = "timestamp", qualifiedByName = "mapLongToInstant")
    IndicatorValue toIndicatorValue(MassiveIndicatorsResponseDto.IndicatorValue dto);

    MassiveTickerIndicatorRequestParamDto toMassiveTickerIndicatorRequestParamDto(RetrieveIndicators retrieveIndicators);

    @Mapping(source = "results.underlying.aggregates", target = "aggregates")
    @Mapping(source = "results.values", target = "values")
    MacdDataReport toMacdDataReport(MassiveMacdResponseDto dto);

    @Mapping(source = "timestamp", target = "timestamp", qualifiedByName = "mapLongToInstant")
    MacdValue toMacdValue(MassiveMacdResponseDto.MacdValue dto);

    MassiveTickerMacdRequestParamDto toMassiveTickerMacdRequestParamDto(RetrieveMacdIndicators retrieveMacdIndicators);

    @Named("mapLongToInstant")
    default Instant mapLongToInstant(long timestamp) {
        return Instant.ofEpochMilli(timestamp);
    }
}
