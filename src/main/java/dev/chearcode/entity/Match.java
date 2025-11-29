package dev.chearcode.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "matches",
        check = {
                @CheckConstraint(constraint = Match.PLAYERS_CONSTRAINT_SQL, name = Match.PLAYERS_CONSTRAINT_NAME),
                @CheckConstraint(constraint = Match.WINNER_CONSTRAINT_SQL, name = Match.WINNER_CONSTRAINT_NAME)
        }
)
public class Match {
    protected static final String PLAYERS_CONSTRAINT_SQL = "first_player_id != second_player_id";
    protected static final String PLAYERS_CONSTRAINT_NAME = "different_players";
    protected static final String WINNER_CONSTRAINT_SQL = "winner_id IN (first_player_id, second_player_id)";
    protected static final String WINNER_CONSTRAINT_NAME = "winner_is_match_player";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(updatable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "first_player_id", nullable = false, updatable = false)
    private Player firstPlayer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "second_player_id", nullable = false, updatable = false)
    private Player secondPlayer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "winner_id", nullable = false, updatable = false)
    private Player winner;

    protected Match() {
    }

    public Match(Player firstPlayer, Player secondPlayer, Player winner) {
        this.firstPlayer = firstPlayer;
        this.secondPlayer = secondPlayer;
        this.winner = winner;
    }

    public Long getId() {
        return id;
    }

    public Player getFirstPlayer() {
        return firstPlayer;
    }

    public Player getSecondPlayer() {
        return secondPlayer;
    }

    public Player getWinner() {
        return winner;
    }
}
