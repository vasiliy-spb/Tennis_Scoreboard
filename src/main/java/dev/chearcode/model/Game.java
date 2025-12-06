package dev.chearcode.model;

public class Game extends BaseLevel<Game.Point> {
    private static final String WINNER_SCORE_VALUE = "GAME";
    private boolean finished = false;

    public Game(TennisPlayer firstPlayer, TennisPlayer secondPlayer) {
        super(firstPlayer, secondPlayer);
    }

    protected Point getInitScore() {
        return Point.LOVE;
    }

    protected void addPoint(TennisPlayer player) {
        TennisPlayer opponent = getOpponent(player);
        Point playersPoint = scores.get(player);
        Point opponentsPoint = scores.get(opponent);

        switch (playersPoint) {
            case LOVE -> scores.put(player, Point.FIFTEEN);
            case FIFTEEN -> scores.put(player, Point.THIRTY);
            case THIRTY -> scores.put(player, Point.FORTY);
            case FORTY -> {
                if (opponentsPoint == Point.FORTY) {
                    scores.put(player, Point.ADVANTAGE);
                } else if (opponentsPoint == Point.ADVANTAGE) {
                    scores.put(opponent, Point.FORTY);
                } else {
                    finished = true;
                }
            }
            case ADVANTAGE -> finished = true;
        }
    }

    protected boolean finishCondition() {
        return finished;
    }

    @Override
    protected TennisPlayer getWinnerByScore() {
        return scores.get(firstPlayer).ordinal() > scores.get(secondPlayer).ordinal() ?
                firstPlayer : secondPlayer;
    }

    private TennisPlayer getOpponent(TennisPlayer player) {
        return player.equals(firstPlayer) ?
                secondPlayer : firstPlayer;
    }

    @Override
    public String getScoreValue(TennisPlayer player) {
        if (finishCondition() && isWinner(player)) {
            return WINNER_SCORE_VALUE;
        }
        return scores.get(player).display();
    }

    private boolean isWinner(TennisPlayer player) {
        return player.equals(getWinner());
    }

    protected enum Point {
        LOVE("0"),
        FIFTEEN("15"),
        THIRTY("30"),
        FORTY("40"),
        ADVANTAGE("AD");

        private final String display;

        Point(String display) {
            this.display = display;
        }

        public String display() {
            return display;
        }
    }
}
