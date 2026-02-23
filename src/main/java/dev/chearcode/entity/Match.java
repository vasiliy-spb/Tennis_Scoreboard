package dev.chearcode.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = Match.TABLE_NAME,
        check = {
                @CheckConstraint(constraint = Match.PLAYERS_CONSTRAINT_SQL, name = Match.PLAYERS_CONSTRAINT_NAME),
                @CheckConstraint(constraint = Match.WINNER_CONSTRAINT_SQL, name = Match.WINNER_CONSTRAINT_NAME)
        }
)
public class Match {
    private static final String FIRST_PLAYER_COLUMN_NAME = "first_player_id";
    private static final String SECOND_PLAYER_COLUMN_NAME = "second_player_id";
    private static final String WINNER_COLUMN_NAME = "winner_id";

    static final String TABLE_NAME = "tennis_matches";
    static final String PLAYERS_CONSTRAINT_SQL = FIRST_PLAYER_COLUMN_NAME + "!=" + SECOND_PLAYER_COLUMN_NAME;
    static final String PLAYERS_CONSTRAINT_NAME = "different_players";
    static final String WINNER_CONSTRAINT_SQL =
            WINNER_COLUMN_NAME + " IN (" + FIRST_PLAYER_COLUMN_NAME + ", " + SECOND_PLAYER_COLUMN_NAME + ")";
    static final String WINNER_CONSTRAINT_NAME = "winner_is_match_player";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(updatable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = FIRST_PLAYER_COLUMN_NAME, nullable = false, updatable = false)
    private Player firstPlayer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = SECOND_PLAYER_COLUMN_NAME, nullable = false, updatable = false)
    private Player secondPlayer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = WINNER_COLUMN_NAME, nullable = false, updatable = false)
    private Player winner;

    public Match(Player firstPlayer, Player secondPlayer, Player winner) {
        this.firstPlayer = firstPlayer;
        this.secondPlayer = secondPlayer;
        this.winner = winner;
    }
}
