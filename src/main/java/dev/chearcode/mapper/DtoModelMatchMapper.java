package dev.chearcode.mapper;

import dev.chearcode.dto.CreateMatchRequestDto;
import dev.chearcode.dto.OngoingMatchDto;
import dev.chearcode.model.TennisMatch;
import dev.chearcode.model.TennisPlayer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.UUID;

@Mapper(uses = DtoModelPlayerMapper.class)
public interface DtoModelMatchMapper {
    DtoModelMatchMapper INSTANCE = Mappers.getMapper(DtoModelMatchMapper.class);

    @Mapping(target = "firstPlayer", source = "firstPlayerName")
    @Mapping(target = "secondPlayer", source = "secondPlayerName")
    @Mapping(target = "levels", ignore = true)
    TennisMatch toTennisMatch(CreateMatchRequestDto requestDto);

    default OngoingMatchDto toOngoingMatchDto(TennisMatch tennisMatch, UUID matchId) {
        if (tennisMatch == null) {
            return null;
        }

        TennisPlayer firstPlayer = tennisMatch.getFirstPlayer();
        TennisPlayer secondPlayer = tennisMatch.getSecondPlayer();

        if (firstPlayer == null || secondPlayer == null) {
            return null;
        }

        String id = matchId == null ? "" : matchId.toString();
        TennisPlayer winner = tennisMatch.isFinished() ? tennisMatch.getWinner() : null;

        return new OngoingMatchDto(
                id,
                firstPlayer.getName(),
                secondPlayer.getName(),
                tennisMatch.getCurrentGameValue(firstPlayer),
                tennisMatch.getCurrentGameValue(secondPlayer),
                tennisMatch.getCurrentSetValue(firstPlayer),
                tennisMatch.getCurrentSetValue(secondPlayer),
                tennisMatch.getScoreValue(firstPlayer),
                tennisMatch.getScoreValue(secondPlayer),
                tennisMatch.isFinished(),
                winner != null ? winner.getName() : null
        );
    }
}
