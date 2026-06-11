package it.francesco.bonvecchio.tickers.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveSearchTickersRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveRelatedCompaniesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickerOverviewResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickerTypesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveTickersResponseDto;
import it.francesco.bonvecchio.shared.domain.Market;
import it.francesco.bonvecchio.tickers.domain.model.RelatedTickers;
import it.francesco.bonvecchio.tickers.domain.model.SearchTickers;
import it.francesco.bonvecchio.tickers.domain.model.Ticker;
import it.francesco.bonvecchio.tickers.domain.model.TickerOverview;
import it.francesco.bonvecchio.tickers.domain.model.TickerType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDate;
import java.util.List;

@Mapper(componentModel = "jakarta")
public interface TickersMassiveMapper {

    MassiveSearchTickersRequestParamDto mapMassiveRequestParamDto(SearchTickers searchTickers);

    List<Ticker> mapTickersMassiveResponseDto(List<MassiveTickersResponseDto.TickerResultDto> tickerResultDtos);

    @Mapping(source = "market", target = "market")
    Ticker mapTicker(MassiveTickersResponseDto.TickerResultDto tickerResultDto);

    TickerOverview mapTickerOverview(MassiveTickerOverviewResponseDto.TickerOverviewDto dto);

    List<TickerType> mapTickerTypes(List<MassiveTickerTypesResponseDto.TickerTypeDto> tickerTypeDtos);

    @Mapping(source = "ticker", target = "ticker")
    @Mapping(source = "results", target = "related")
    RelatedTickers mapRelatedTickers(MassiveRelatedCompaniesResponseDto dto);

    default String mapRelatedCompany(MassiveRelatedCompaniesResponseDto.RelatedCompanyDto dto) {
        return dto == null ? null : dto.ticker();
    }

    default Market mapMarket(String market) {
        return market == null ? null : Market.fromString(market);
    }

    default LocalDate mapLocalDate(String date) {
        return date == null ? null : LocalDate.parse(date);
    }
}
