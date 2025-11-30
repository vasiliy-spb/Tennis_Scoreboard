package dev.chearcode.repository;

import dev.chearcode.config.HibernateManager;
import dev.chearcode.entity.Match;
import dev.chearcode.entity.Player;

import java.util.List;

public class MatchRepositoryImpl implements MatchRepository {
    private static final String FIND_ALL_HQL = """
            SELECT DISTINCT m
            FROM Match m
            LEFT JOIN FETCH m.firstPlayer fp
            LEFT JOIN FETCH m.secondPlayer sp
            LEFT JOIN FETCH m.winner
            """;
    private static final String COUNT_ALL_HQL = """
            SELECT COUNT(DISTINCT m) FROM Match m
            LEFT JOIN m.firstPlayer fp
            LEFT JOIN m.secondPlayer sp
            """;
    private static final String FILTER_BY_NAME_HQL = """
            WHERE LOWER(fp.name) LIKE LOWER(:name) OR LOWER(sp.name) LIKE LOWER(:name)
            """;

    private static final String ORDER_HQL = """
            ORDER BY m.id DESC
            """;
    private static final String FIND_ALL_BY_PLAYER_HQL = FIND_ALL_HQL + FILTER_BY_NAME_HQL + ORDER_HQL;
    private static final String COUNT_ALL_BY_PLAYER_HQL = COUNT_ALL_HQL + FILTER_BY_NAME_HQL;
    private static final String INSERT_MATCH_HQL = """
            INSERT INTO matches (first_player_id, second_player_id, winner_id)
            VALUES (
                (SELECT ID FROM FINAL TABLE (MERGE INTO players (name) KEY (name) VALUES (:firstPlayerName))),
                (SELECT ID FROM FINAL TABLE (MERGE INTO players (name) KEY (name) VALUES (:secondPlayerName))),
                (SELECT ID FROM FINAL TABLE (MERGE INTO players (name) KEY (name) VALUES (:winnerName)))
            );
            """;

    @Override
    public List<Match> findAllByPlayer(String name, int limit, int offset) {
        String nameArgument = "%" + escapeSqlWildcard(name) + "%";
        return HibernateManager.getSession()
                .createQuery(FIND_ALL_BY_PLAYER_HQL, Match.class)
                .setParameter("name", nameArgument)
                .setMaxResults(limit)
                .setFirstResult(offset)
                .getResultList();
    }

    @Override
    public List<Match> findAll(int limit, int offset) {
        return HibernateManager.getSession()
                .createQuery(FIND_ALL_HQL + ORDER_HQL, Match.class)
                .setMaxResults(limit)
                .setFirstResult(offset)
                .getResultList();
    }

    @Override
    public long countAll() {
        return HibernateManager.getSession()
                .createQuery(COUNT_ALL_HQL, Long.class)
                .uniqueResult();
    }

    @Override
    public long countAllByPlayer(String name) {
        String nameArgument = "%" + escapeSqlWildcard(name) + "%";
        return HibernateManager.getSession()
                .createQuery(COUNT_ALL_BY_PLAYER_HQL, Long.class)
                .setParameter("name", nameArgument)
                .uniqueResult();
    }

    private String escapeSqlWildcard(String input) {
        return input.replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");
    }

    @Override
    public void save(Match match) {
        Player firstPlayer = match.getFirstPlayer();
        Player secondPlayer = match.getSecondPlayer();
        Player winner = match.getWinner();

        HibernateManager.getSession()
                .createNativeQuery(INSERT_MATCH_HQL, Integer.class)
                .setParameter("firstPlayerName", firstPlayer.getName())
                .setParameter("secondPlayerName", secondPlayer.getName())
                .setParameter("winnerName", winner.getName())
                .executeUpdate();
    }
}
