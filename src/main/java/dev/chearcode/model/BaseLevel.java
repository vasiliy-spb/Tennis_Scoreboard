package dev.chearcode.model;

import java.util.HashMap;
import java.util.Map;

public abstract class BaseLevel<T> implements TennisLevel {
    protected final TennisPlayer firstPlayer;
    protected final TennisPlayer secondPlayer;
    protected final Map<TennisPlayer, T> scores;

    public BaseLevel(TennisPlayer firstPlayer, TennisPlayer secondPlayer) {
        this.firstPlayer = firstPlayer;
        this.secondPlayer = secondPlayer;
        this.scores = initScores();
    }

    private Map<TennisPlayer, T> initScores() {
        return new HashMap<>(Map.of(
                firstPlayer, getInitScore(),
                secondPlayer, getInitScore())
        );
    }

    @Override
    public void pointWonBy(TennisPlayer player) {
        checkState();

        addPoint(player);
    }

    private void checkState() {
        if (isFinished()) {
            throw new IllegalStateException(getClass().getSimpleName() + " already finished.");
        }
    }

    @Override
    public boolean isFinished() {
        return finishCondition();
    }

    @Override
    public TennisPlayer getWinner() {
        if (!isFinished()) {
            throw new IllegalStateException("There is no winner yet.");
        }
        return getWinnerByScore();
    }

    public TennisPlayer getFirstPlayer() {
        return firstPlayer;
    }

    public TennisPlayer getSecondPlayer() {
        return secondPlayer;
    }

    protected abstract T getInitScore();

    protected abstract boolean finishCondition();

    protected abstract void addPoint(TennisPlayer player);

    protected abstract TennisPlayer getWinnerByScore();
}
