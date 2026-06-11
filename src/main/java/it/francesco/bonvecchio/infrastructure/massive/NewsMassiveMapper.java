package it.francesco.bonvecchio.infrastructure.massive;

import it.francesco.bonvecchio.infrastructure.client.massive.dto.request.MassiveNewsRequestParamDto;
import it.francesco.bonvecchio.infrastructure.client.massive.dto.response.MassiveNewsResponseDto;
import it.francesco.bonvecchio.domain.model.NewsArticle;
import it.francesco.bonvecchio.domain.model.RetrieveNews;
import org.mapstruct.Mapper;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Mapper(componentModel = "jakarta")
public interface NewsMassiveMapper {

    List<NewsArticle> toNewsArticles(List<MassiveNewsResponseDto.ArticleDto> articleDtos);

    MassiveNewsRequestParamDto toMassiveNewsRequestParamDto(RetrieveNews retrieveNews);

    default Instant mapInstant(String value) {
        return value == null ? null : Instant.parse(value);
    }

    default String mapDate(LocalDate date) {
        return date == null ? null : date.toString();
    }
}
