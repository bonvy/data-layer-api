package it.francesco.bonvecchio.aggregates.infrastructure.web;

import it.francesco.bonvecchio.aggregates.domain.model.RetrieveCustomBars;
import it.francesco.bonvecchio.aggregates.infrastructure.web.dto.RetrieveBarsQueryDto;
import it.francesco.bonvecchio.shared.domain.TimeSpan;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDate;

@Mapper(componentModel = "jakarta")
public interface AggregatesWebMapper {

    @Mapping(target = "ticker", expression = "java(ticker)")
    @Mapping(target = "multiplier", expression = "java(multiplier)")
    @Mapping(target = "timeSpan", expression = "java(timeSpan)")
    @Mapping(target = "from", expression = "java(from)")
    @Mapping(target = "to", expression = "java(to)")
    RetrieveCustomBars toRetrieveCustomBarsFromDto(String ticker, int multiplier, TimeSpan timeSpan,
                                                   LocalDate from, LocalDate to, RetrieveBarsQueryDto dto);
}
