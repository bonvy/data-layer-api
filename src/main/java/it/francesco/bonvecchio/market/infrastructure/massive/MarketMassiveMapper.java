package it.francesco.bonvecchio.market.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveExchangesResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMarketHolidayDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveMarketStatusResponseDto;
import it.francesco.bonvecchio.market.domain.model.Exchange;
import it.francesco.bonvecchio.market.domain.model.MarketHoliday;
import it.francesco.bonvecchio.market.domain.model.MarketStatus;
import org.mapstruct.Mapper;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Mapper(componentModel = "jakarta")
public interface MarketMassiveMapper {

    List<Exchange> toExchanges(List<MassiveExchangesResponseDto.ExchangeDto> exchangeDtos);

    MarketStatus toMarketStatus(MassiveMarketStatusResponseDto dto);

    List<MarketHoliday> toMarketHolidays(List<MassiveMarketHolidayDto> marketHolidayDtos);

    default LocalDate mapLocalDate(String date) {
        return date == null ? null : LocalDate.parse(date);
    }

    default Instant mapInstant(String value) {
        return value == null ? null : Instant.parse(value);
    }
}
