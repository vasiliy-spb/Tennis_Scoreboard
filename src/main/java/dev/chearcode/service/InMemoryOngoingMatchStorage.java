package dev.chearcode.service;

import dev.chearcode.exception.EntityNotFoundException;
import dev.chearcode.model.TennisMatch;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryOngoingMatchStorage implements OngoingMatchStorage {
    private final Map<UUID, TennisMatch> matches;

    public InMemoryOngoingMatchStorage() {
        this.matches = new ConcurrentHashMap<>();
    }

    @Override
    public UUID add(TennisMatch match) {
        UUID matchId = UUID.randomUUID();
        matches.put(matchId, match);
        return matchId;
    }

    @Override
    public TennisMatch get(UUID matchId) {
        TennisMatch tennisMatch = matches.get(matchId);

        if (tennisMatch == null) {
            throw new EntityNotFoundException("OngoingMatch not found");
        }

        return tennisMatch;
    }

    @Override
    public void remove(UUID matchId) {
        matches.remove(matchId);
    }
}
