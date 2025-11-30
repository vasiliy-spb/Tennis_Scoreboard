package dev.chearcode.service;

import dev.chearcode.exception.EntityNotFoundException;
import dev.chearcode.model.TennisMatch;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class OngoingMatchesStorage {
    private final Map<UUID, TennisMatch> matches;

    public OngoingMatchesStorage() {
        this.matches = new ConcurrentHashMap<>();
    }

    public void add(UUID matchId, TennisMatch match) {
        matches.put(matchId, match);
    }

    public TennisMatch get(UUID matchId) {
        TennisMatch tennisMatch = matches.get(matchId);

        if (tennisMatch == null) {
            throw new EntityNotFoundException("OngoingMatch not found");
        }

        return tennisMatch;
    }

    public void remove(UUID matchId) {
        matches.remove(matchId);
    }
}
