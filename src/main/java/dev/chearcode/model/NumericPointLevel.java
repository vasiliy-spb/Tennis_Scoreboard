package dev.chearcode.model;

public abstract class NumericPointLevel extends BaseLevel<Integer> {
    private final int minScoreToWin;

    public NumericPointLevel(TennisPlayer firstPlayer, TennisPlayer secondPlayer, int minScoreToWin) {
        super(firstPlayer, secondPlayer);
        this.minScoreToWin = minScoreToWin;
    }

    @Override
    protected Integer getInitScore() {
        return 0;
    }

    @Override
    protected TennisPlayer getWinnerByScore() {
        return scores.get(firstPlayer) > scores.get(secondPlayer) ? firstPlayer : secondPlayer;
    }

    @Override
    public String getScoreValue(TennisPlayer player) {
        return String.valueOf(scores.get(player));
    }

    protected int getScoreDiff() {
        return Math.abs(scores.get(firstPlayer) - scores.get(secondPlayer));
    }

    protected boolean hasAnyoneAchieveVictoryScore() {
        return scores.get(firstPlayer) >= minScoreToWin ||
               scores.get(secondPlayer) >= minScoreToWin;
    }
}
