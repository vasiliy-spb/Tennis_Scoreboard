package dev.chearcode.mapper;

import dev.chearcode.dto.MatchDto;
import dev.chearcode.dto.MatchesDto;
import dev.chearcode.entity.Match;
import dev.chearcode.util.PaginationHelper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(uses = EntityDtoPlayerMapper.class)
public interface EntityDtoMatchMapper {
    EntityDtoMatchMapper INSTANCE = Mappers.getMapper(EntityDtoMatchMapper.class);

    @Mapping(target = "firstPlayerName", source = "match.firstPlayer")
    @Mapping(target = "secondPlayerName", source = "match.secondPlayer")
    @Mapping(target = "winnerName", source = "match.winner")
    MatchDto toMatchDto(Match match);

    List<MatchDto> toMatchDtoList(List<Match> matches);

    @Mapping(target = "page", source = "pagination.currentPage")
    @Mapping(target = "totalPages", source = "pagination.totalPages")
    @Mapping(target = "hasPrevious", expression = "java(pagination.hasPrevious())")
    @Mapping(target = "hasNext", expression = "java(pagination.hasNext())")
    MatchesDto toMatchesDto(List<Match> matches, PaginationHelper.Pagination pagination, String filter);
}
