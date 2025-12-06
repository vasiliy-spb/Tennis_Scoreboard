package dev.chearcode.model;

public abstract class NumericPointLevel extends BaseLevel<Integer> {
    private static final int INITIAL_SCORE = 0;
    private final int minScoreToWin;

    public NumericPointLevel(TennisPlayer firstPlayer, TennisPlayer secondPlayer, int minScoreToWin) {
        super(firstPlayer, secondPlayer);
        this.minScoreToWin = minScoreToWin;
    }

    @Override
    protected Integer getInitScore() {
        return INITIAL_SCORE;
    }

    @Override
    protected TennisPlayer getWinnerByScore() {
        return scores.get(firstPlayer) > scores.get(secondPlayer) ?
                firstPlayer : secondPlayer;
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
