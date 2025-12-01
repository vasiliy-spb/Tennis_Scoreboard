package dev.chearcode.service;

import dev.chearcode.model.TennisMatch;

import java.util.UUID;

public interface OngoingMatchStorage {
    UUID add(TennisMatch match);

    TennisMatch get(UUID matchId);

    void remove(UUID matchId);
}
