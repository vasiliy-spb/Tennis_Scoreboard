package dev.chearcode.service;

import dev.chearcode.dto.CreateMatchRequestDto;
import dev.chearcode.dto.MatchesDto;
import dev.chearcode.dto.OngoingMatchDto;
import dev.chearcode.entity.Match;
import dev.chearcode.mapper.DtoModelMatchMapper;
import dev.chearcode.mapper.DtoModelPlayerMapper;
import dev.chearcode.mapper.EntityDtoMatchMapper;
import dev.chearcode.mapper.ModelEntityMatchMapper;
import dev.chearcode.model.TennisMatch;
import dev.chearcode.model.TennisPlayer;
import dev.chearcode.repository.MatchRepository;
import dev.chearcode.util.PaginationHelper;

import java.util.List;
import java.util.UUID;

public class MatchService {
    private final MatchRepository matchRepository;
    private final OngoingMatchesStorage ongoingMatchesStorage;

    public MatchService(MatchRepository matchRepository, OngoingMatchesStorage ongoingMatchesStorage) {
        this.matchRepository = matchRepository;
        this.ongoingMatchesStorage = ongoingMatchesStorage;
    }

    public UUID createMatch(CreateMatchRequestDto requestDto) {
        UUID matchId = UUID.randomUUID();
        TennisMatch tennisMatch = DtoModelMatchMapper.INSTANCE.toTennisMatch(requestDto);

        ongoingMatchesStorage.add(matchId, tennisMatch);

        return matchId;
    }

    public MatchesDto getMatches(String filter, int limit, String pageParam) {
        PaginationHelper.Pagination pagination = PaginationHelper.calculatePagination(
                pageParam,
                () -> getTotalMatches(filter),
                limit
        );

        List<Match> matches = getMatches(filter, limit, pagination.offset());

        return EntityDtoMatchMapper.INSTANCE.toMatchesDto(matches, pagination, filter);
    }

    private List<Match> getMatches(String filter, int limit, int offset) {
        if (isExists(filter)) {
            return matchRepository.findAllByPlayer(filter, limit, offset);
        }
        return matchRepository.findAll(limit, offset);
    }

    private boolean isExists(String filter) {
        return filter != null && !filter.isBlank();
    }

    public long getTotalMatches(String filter) {
        if (isExists(filter)) {
            return matchRepository.countAllByPlayer(filter);
        }
        return matchRepository.countAll();
    }

    public OngoingMatchDto processWinningPoint(String playerName, UUID matchId) {
        TennisMatch tennisMatch = ongoingMatchesStorage.get(matchId);
        addPoint(playerName, tennisMatch);

        if (tennisMatch.isFinished()) {
            saveFinishedMatch(tennisMatch);
            ongoingMatchesStorage.remove(matchId);
        }

        return DtoModelMatchMapper.INSTANCE.toOngoingMatchDto(tennisMatch, matchId);
    }

    private void addPoint(String playerName, TennisMatch tennisMatch) {
        TennisPlayer player = DtoModelPlayerMapper.INSTANCE.toTennisPlayer(playerName);
        tennisMatch.pointWonBy(player);
    }

    private void saveFinishedMatch(TennisMatch tennisMatch) {
        Match match = ModelEntityMatchMapper.INSTANCE.toMatch(tennisMatch);
        matchRepository.save(match);
    }

    public OngoingMatchDto getOngoingMatch(UUID matchId) {
        TennisMatch tennisMatch = ongoingMatchesStorage.get(matchId);
        return DtoModelMatchMapper.INSTANCE.toOngoingMatchDto(tennisMatch, matchId);
    }
}
