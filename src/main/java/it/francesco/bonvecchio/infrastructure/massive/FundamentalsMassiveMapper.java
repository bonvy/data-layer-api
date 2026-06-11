package it.francesco.bonvecchio.infrastructure.massive;

import it.francesco.bonvecchio.domain.model.RetrieveShortInterest;
import it.francesco.bonvecchio.domain.model.RetrieveShortVolume;
import it.francesco.bonvecchio.domain.model.ShortInterest;
import it.francesco.bonvecchio.domain.model.ShortVolume;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveShortInterestRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveShortVolumeRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveShortInterestResponseDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveShortVolumeResponseDto;
import org.mapstruct.Mapper;

import java.time.LocalDate;
import java.util.List;

@Mapper(componentModel = "jakarta")
public interface FundamentalsMassiveMapper {

    List<ShortInterest> toShortInterests(List<MassiveShortInterestResponseDto.ShortInterestDto> shortInterestDtos);

    List<ShortVolume> toShortVolumes(List<MassiveShortVolumeResponseDto.ShortVolumeDto> shortVolumeDtos);

    MassiveShortInterestRequestParamDto toMassiveShortInterestRequestParamDto(RetrieveShortInterest retrieveShortInterest);

    MassiveShortVolumeRequestParamDto toMassiveShortVolumeRequestParamDto(RetrieveShortVolume retrieveShortVolume);

    default LocalDate mapLocalDate(String date) {
        return date == null ? null : LocalDate.parse(date);
    }

    default String mapDate(LocalDate date) {
        return date == null ? null : date.toString();
    }
}
