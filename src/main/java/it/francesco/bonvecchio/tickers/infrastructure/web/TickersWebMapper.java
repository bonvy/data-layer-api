package it.francesco.bonvecchio.tickers.infrastructure.web;

import it.francesco.bonvecchio.tickers.domain.model.SearchTickers;
import it.francesco.bonvecchio.tickers.domain.model.Ticker;
import it.francesco.bonvecchio.tickers.infrastructure.web.dto.RetrievedTickerDto;
import it.francesco.bonvecchio.tickers.infrastructure.web.dto.TickerQueryParamDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "jakarta")
public interface TickersWebMapper {

    SearchTickers mapTickersQueryParamDto(TickerQueryParamDto queryParamDto);

    RetrievedTickerDto mapRetrievedTickerDto(Ticker ticker);

    List<RetrievedTickerDto> mapRetrievedTickersDto(List<Ticker> tickers);
}
