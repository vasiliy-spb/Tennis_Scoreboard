package dev.chearcode.service;

import dev.chearcode.dto.CreateMatchRequestDto;
import dev.chearcode.dto.OngoingMatchDto;
import dev.chearcode.mapper.DtoModelMatchMapper;
import dev.chearcode.mapper.DtoModelPlayerMapper;
import dev.chearcode.model.TennisMatch;
import dev.chearcode.model.TennisPlayer;

import java.util.UUID;

public class OngoingMatchService {
    private final OngoingMatchStorage ongoingMatchStorage;
    private final PersistenceMatchService persistenceMatchService;


    public OngoingMatchService(OngoingMatchStorage ongoingMatchStorage, PersistenceMatchService persistenceMatchService) {
        this.ongoingMatchStorage = ongoingMatchStorage;
        this.persistenceMatchService = persistenceMatchService;
    }

    public UUID createMatch(CreateMatchRequestDto requestDto) {
        TennisMatch tennisMatch = DtoModelMatchMapper.INSTANCE.toTennisMatch(requestDto);

        return ongoingMatchStorage.add(tennisMatch);
    }

    public OngoingMatchDto getOngoingMatch(UUID matchId) {
        TennisMatch tennisMatch = ongoingMatchStorage.get(matchId);
        return DtoModelMatchMapper.INSTANCE.toOngoingMatchDto(tennisMatch, matchId);
    }

    public OngoingMatchDto addPointToMatch(UUID matchId, String playerName) {
        TennisMatch tennisMatch = ongoingMatchStorage.get(matchId);
        addPoint(playerName, tennisMatch);

        if (tennisMatch.isFinished()) {
            finishMatch(matchId, tennisMatch);
        }

        return DtoModelMatchMapper.INSTANCE.toOngoingMatchDto(tennisMatch, matchId);
    }

    private void addPoint(String playerName, TennisMatch tennisMatch) {
        TennisPlayer player = DtoModelPlayerMapper.INSTANCE.toTennisPlayer(playerName);
        tennisMatch.pointWonBy(player);
    }

    private void finishMatch(UUID matchId, TennisMatch tennisMatch) {
        ongoingMatchStorage.remove(matchId);
        persistenceMatchService.saveFinishedMatch(tennisMatch);
    }
}
