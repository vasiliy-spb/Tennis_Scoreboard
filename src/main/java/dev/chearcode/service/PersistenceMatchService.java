package dev.chearcode.service;

import dev.chearcode.dto.MatchesDto;
import dev.chearcode.model.TennisMatch;

public interface PersistenceMatchService {
    void save(TennisMatch tennisMatch);

    MatchesDto getMatches(String filter, int matchesPerPage, String pageParam);
}
