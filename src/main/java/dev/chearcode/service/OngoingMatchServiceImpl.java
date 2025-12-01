package dev.chearcode.service;

import dev.chearcode.dto.CreateMatchRequestDto;
import dev.chearcode.dto.OngoingMatchDto;
import dev.chearcode.mapper.DtoModelMatchMapper;
import dev.chearcode.mapper.DtoModelPlayerMapper;
import dev.chearcode.model.TennisMatch;
import dev.chearcode.model.TennisPlayer;

import java.util.UUID;

public class OngoingMatchServiceImpl implements OngoingMatchService {
    private final OngoingMatchStorage ongoingMatchStorage;
    private final PersistenceMatchService persistenceMatchService;
    private final DtoModelMatchMapper dtoModelMatchMapper;
    private final DtoModelPlayerMapper dtoModelPlayerMapper;

    public OngoingMatchServiceImpl(
            OngoingMatchStorage ongoingMatchStorage,
            PersistenceMatchService persistenceMatchService,
            DtoModelMatchMapper dtoModelMatchMapper,
            DtoModelPlayerMapper dtoModelPlayerMapper
    ) {
        this.ongoingMatchStorage = ongoingMatchStorage;
        this.persistenceMatchService = persistenceMatchService;
        this.dtoModelMatchMapper = dtoModelMatchMapper;
        this.dtoModelPlayerMapper = dtoModelPlayerMapper;
    }

    @Override
    public UUID create(CreateMatchRequestDto createMatchDto) {
        TennisMatch tennisMatch = dtoModelMatchMapper.toTennisMatch(createMatchDto);

        return ongoingMatchStorage.add(tennisMatch);
    }

    @Override
    public OngoingMatchDto get(UUID matchId) {
        TennisMatch tennisMatch = ongoingMatchStorage.get(matchId);
        return dtoModelMatchMapper.toOngoingMatchDto(tennisMatch, matchId);
    }

    @Override
    public OngoingMatchDto addPointTo(UUID matchId, String playerName) {
        TennisMatch tennisMatch = ongoingMatchStorage.get(matchId);
        addPoint(playerName, tennisMatch);

        if (tennisMatch.isFinished()) {
            finishMatch(matchId, tennisMatch);
        }

        return dtoModelMatchMapper.toOngoingMatchDto(tennisMatch, matchId);
    }

    private void addPoint(String playerName, TennisMatch tennisMatch) {
        TennisPlayer player = dtoModelPlayerMapper.toTennisPlayer(playerName);
        tennisMatch.pointWonBy(player);
    }

    private void finishMatch(UUID matchId, TennisMatch tennisMatch) {
        ongoingMatchStorage.remove(matchId);
        persistenceMatchService.save(tennisMatch);
    }
}
