package dev.chearcode.model;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public abstract class CompositeTennisLevel extends NumericPointLevel {
    protected Deque<TennisLevel> levels;

    protected CompositeTennisLevel(TennisPlayer firstPlayer, TennisPlayer secondPlayer, int minScoreToWin) {
        super(firstPlayer, secondPlayer, minScoreToWin);
        this.levels = new ArrayDeque<>();
        levels.add(createInitialLevel());
    }

    @Override
    protected void addPoint(TennisPlayer player) {
        TennisLevel current = getActiveSubLevel();
        current.pointWonBy(player);

        if (current.isFinished()) {
            scores.merge(player, 1, Integer::sum);
            if (!isFinished()) {
                levels.add(createNextLevel());
            }
        }
    }

    public List<TennisLevel> getLevels() {
        return List.copyOf(levels);
    }

    public TennisLevel getActiveSubLevel() {
        return levels.peekLast();
    }

    protected abstract TennisLevel createInitialLevel();

    protected abstract TennisLevel createNextLevel();
}
