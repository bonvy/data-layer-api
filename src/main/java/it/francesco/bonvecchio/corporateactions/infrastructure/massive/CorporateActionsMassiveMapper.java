package it.francesco.bonvecchio.corporateactions.infrastructure.massive;

import it.francesco.bonvecchio.corporateactions.domain.model.Dividend;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveDividends;
import it.francesco.bonvecchio.corporateactions.domain.model.RetrieveSplits;
import it.francesco.bonvecchio.corporateactions.domain.model.Split;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveDividendsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveSplitsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveDividendsResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveSplitsResponseDto;
import org.mapstruct.Mapper;

import java.time.LocalDate;
import java.util.List;

@Mapper(componentModel = "jakarta")
public interface CorporateActionsMassiveMapper {

    List<Split> toSplits(List<MassiveSplitsResponseDto.SplitDto> splitDtos);

    List<Dividend> toDividends(List<MassiveDividendsResponseDto.DividendDto> dividendDtos);

    MassiveSplitsRequestParamDto toMassiveSplitsRequestParamDto(RetrieveSplits retrieveSplits);

    MassiveDividendsRequestParamDto toMassiveDividendsRequestParamDto(RetrieveDividends retrieveDividends);

    default LocalDate mapLocalDate(String date) {
        return date == null ? null : LocalDate.parse(date);
    }

    default String mapDate(LocalDate date) {
        return date == null ? null : date.toString();
    }
}
