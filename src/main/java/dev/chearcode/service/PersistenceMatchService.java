package dev.chearcode.service;

import dev.chearcode.dto.MatchesDto;
import dev.chearcode.entity.Match;
import dev.chearcode.mapper.EntityDtoMatchMapper;
import dev.chearcode.mapper.ModelEntityMatchMapper;
import dev.chearcode.model.TennisMatch;
import dev.chearcode.repository.MatchRepository;
import dev.chearcode.util.PaginationHelper;

import java.util.List;

public class PersistenceMatchService {
    private final MatchRepository matchRepository;

    public PersistenceMatchService(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    public void saveFinishedMatch(TennisMatch tennisMatch) {
        Match match = ModelEntityMatchMapper.INSTANCE.toMatch(tennisMatch);
        matchRepository.save(match);
    }

    public MatchesDto getMatches(String filter, int matchesPerPage, String pageParam) {
        PaginationHelper.Pagination pagination = PaginationHelper.calculatePagination(
                pageParam,
                () -> countMatches(filter),
                matchesPerPage
        );

        List<Match> matches = findPaginatedMatches(filter, matchesPerPage, pagination.offset());

        return EntityDtoMatchMapper.INSTANCE.toMatchesDto(matches, pagination, filter);
    }

    private long countMatches(String playerNameFilter) {
        if (isExists(playerNameFilter)) {
            return matchRepository.countAllByPlayer(playerNameFilter);
        }
        return matchRepository.countAll();
    }

    private boolean isExists(String filter) {
        return filter != null && !filter.isBlank();
    }

    private List<Match> findPaginatedMatches(String playerNameFilter, int limit, int offset) {
        if (isExists(playerNameFilter)) {
            return matchRepository.findAllByPlayer(playerNameFilter, limit, offset);
        }
        return matchRepository.findAll(limit, offset);
    }
}
