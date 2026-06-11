package it.francesco.bonvecchio.infrastructure.web;

import it.francesco.bonvecchio.domain.model.RetrieveIndicators;
import it.francesco.bonvecchio.domain.model.RetrieveMacdIndicators;
import it.francesco.bonvecchio.infrastructure.web.dto.RetrieveIndicatorsQueryDto;
import it.francesco.bonvecchio.infrastructure.web.dto.RetrieveMacdQueryDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "jakarta")
public interface IndicatorsWebMapper {

    @Mapping(target = "ticker", expression = "java(ticker)")
    RetrieveIndicators toRetrieveIndicatorsFromDto(String ticker, RetrieveIndicatorsQueryDto dto);

    @Mapping(target = "ticker", expression = "java(ticker)")
    RetrieveMacdIndicators toRetrieveMacdIndicatorsFromDto(String ticker, RetrieveMacdQueryDto dto);
}
