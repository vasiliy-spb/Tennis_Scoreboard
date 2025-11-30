package dev.chearcode.model;

public interface TennisLevel {
    void pointWonBy(TennisPlayer player);

    boolean isFinished();

    TennisPlayer getWinner();

    String getScoreValue(TennisPlayer player);
}
