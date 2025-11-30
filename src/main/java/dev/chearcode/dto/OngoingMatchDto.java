package dev.chearcode.dto;

public record OngoingMatchDto(
        String id,
        String firstPlayerName,
        String secondPlayerName,
        String firstPlayerGameScore,
        String secondPlayerGameScore,
        String firstPlayerSetScore,
        String secondPlayerSetScore,
        String firstPlayerMatchScore,
        String secondPlayerMatchScore,
        boolean finished,
        String winnerName
) {
}
