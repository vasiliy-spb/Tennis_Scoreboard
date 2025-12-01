package dev.chearcode.service;

import dev.chearcode.dto.CreateMatchRequestDto;
import dev.chearcode.dto.OngoingMatchDto;

import java.util.UUID;

public interface OngoingMatchService {
    UUID create(CreateMatchRequestDto createMatchDto);

    OngoingMatchDto get(UUID matchId);

    OngoingMatchDto addPointTo(UUID matchId, String playerName);
}
