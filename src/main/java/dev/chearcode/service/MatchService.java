package dev.chearcode.service;

import dev.chearcode.dto.CreateMatchRequestDto;
import dev.chearcode.entity.Match;
import dev.chearcode.entity.Player;
import dev.chearcode.model.TennisMatch;
import dev.chearcode.model.TennisPlayer;
import dev.chearcode.repository.MatchRepository;

import java.util.List;
import java.util.UUID;

public class MatchService {
    private final MatchRepository matchRepository;
    private final OngoingMatchesService ongoingMatchesService;

    public MatchService(
            MatchRepository matchRepository, OngoingMatchesService ongoingMatchesService) {
        this.matchRepository = matchRepository;
        this.ongoingMatchesService = ongoingMatchesService;
    }

    public UUID add(CreateMatchRequestDto requestDto) {
        TennisPlayer firstPlayer = new TennisPlayer(requestDto.firstPlayerName());
        TennisPlayer secondPlayer = new TennisPlayer(requestDto.secondPlayerName());

        TennisMatch tennisMatch = new TennisMatch(firstPlayer, secondPlayer);
        UUID matchId = UUID.randomUUID();
        ongoingMatchesService.addNewMatch(matchId, tennisMatch);
        return matchId;
    }

    public List<Match> getMatches(String filter, int limit, int offset) {
        if (isNotExists(filter)) {
            return getAll(limit, offset);
        }
        return getAllByName(filter, limit, offset);
    }

    private boolean isNotExists(String filter) {
        return filter == null || filter.isBlank();
    }

    public List<Match> getAll(int limit, int offset) {
        return matchRepository.findAll(limit, offset);
    }

    public List<Match> getAllByName(String name, int limit, int offset) {
        return matchRepository.findAllByPlayer(name, limit, offset);
    }

    public long getTotalMatches(String filter) {
        if (isNotExists(filter)) {
            return countAll();
        }
        return countAllByPlayer(filter);
    }

    public long countAll() {
        return matchRepository.countAll();
    }

    public long countAllByPlayer(String name) {
        return matchRepository.countAllByPlayer(name);
    }
}
