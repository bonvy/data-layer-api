package it.francesco.bonvecchio.indicators.mappers;



import it.francesco.bonvecchio.api.client.com.massive.models.dto.request.MassiveTickerIndicatorRequestParamDto;
import it.francesco.bonvecchio.api.client.com.massive.models.dto.response.MassiveSmaResponseResponseDto;
import it.francesco.bonvecchio.indicators.models.domain.RetriveIndicators;
import it.francesco.bonvecchio.indicators.models.domain.SmaReport;
import it.francesco.bonvecchio.indicators.models.domain.SmaValue;
import it.francesco.bonvecchio.indicators.models.domain.StockAggregate;
import it.francesco.bonvecchio.indicators.models.dto.RetrieveIndicatorsQueryDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.Instant;

@Mapper(componentModel = "jakarta")
public interface SmaMapper {

    @Mapping(source = "results.underlying.aggregates", target = "aggregates")
    @Mapping(source = "results.values", target = "smaValues")
    SmaReport toDomain(MassiveSmaResponseResponseDto dto);


    @Mapping(source = "timestamp", target = "timestamp", qualifiedByName = "mapLongToInstant")
    StockAggregate toStockAggregate(MassiveSmaResponseResponseDto.Aggregate dto);

    @Mapping(source = "timestamp", target = "timestamp", qualifiedByName = "mapLongToInstant")
    @Mapping(source = "value", target = "macdValue")
    SmaValue toSmaValue(MassiveSmaResponseResponseDto.IndicatorValue dto);

    MassiveTickerIndicatorRequestParamDto toMassiveTickerIndicatorRequestParamDto(RetriveIndicators retriveIndicators);

    @Mapping(target = "ticker", expression = "java(ticker)")
    RetriveIndicators  toRetriveIndicatorsFromDto(String ticker, RetrieveIndicatorsQueryDto dto);

    @Named("mapLongToInstant")
    default Instant mapLongToInstant(long timestamp) {
        return Instant.ofEpochMilli(timestamp);
    }
}