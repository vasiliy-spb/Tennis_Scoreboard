package dev.chearcode.dto;

import java.util.List;

public record MatchesDto(
        List<MatchDto> matches,
        String filter,
        int page,
        int totalPages,
        boolean hasPrevious,
        boolean hasNext
) {
}
