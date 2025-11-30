package dev.chearcode.servlet;

import dev.chearcode.entity.Match;
import dev.chearcode.entity.Player;
import dev.chearcode.exception.EntityNotFoundException;
import dev.chearcode.model.TennisMatch;
import dev.chearcode.model.TennisPlayer;
import dev.chearcode.repository.MatchRepository;
import dev.chearcode.service.OngoingMatchesService;
import dev.chearcode.validation.UuidValidator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/match-score")
public class MatchScoreServlet extends BaseServlet {
    private static final String PAGE_NAME = "match-score";
    private OngoingMatchesService ongoingMatchesService;
    private MatchRepository matchRepository;

    @Override
    protected void injectDependencies() {
        this.ongoingMatchesService = getBean(OngoingMatchesService.class);
        this.matchRepository = getBean(MatchRepository.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        UUID uuid = getUuidParam("uuid", req);

        TennisMatch tennisMatch = getOngoingMatch(uuid);

        putMatchAttributes(req, uuid, tennisMatch);

        forwardTo(PAGE_NAME, req, resp);
    }

    private UUID getUuidParam(String uuid, HttpServletRequest req) {
        String matchIdString = req.getParameter(uuid);
        UuidValidator.validate(matchIdString);
        UUID matchId = UUID.fromString(matchIdString);
        return matchId;
    }

    private TennisMatch getOngoingMatch(UUID uuid) {
        TennisMatch tennisMatch = ongoingMatchesService.get(uuid);
        if (tennisMatch == null) {
            throw new EntityNotFoundException("Match not found");
        }
        return tennisMatch;
    }

    private void putMatchAttributes(HttpServletRequest req, UUID uuid, TennisMatch match) {
        TennisPlayer first = match.getFirstPlayer();
        TennisPlayer second = match.getSecondPlayer();

        req.setAttribute("uuid", uuid);
        req.setAttribute("match", match);

        req.setAttribute("firstPlayer", first);
        req.setAttribute("secondPlayer", second);

        req.setAttribute("firstSets", match.getScoreValue(first));
        req.setAttribute("firstGames", match.getCurrentSetValue(first));
        req.setAttribute("firstPoints", match.getCurrentGameValue(first));

        req.setAttribute("secondSets", match.getScoreValue(second));
        req.setAttribute("secondGames", match.getCurrentSetValue(second));
        req.setAttribute("secondPoints", match.getCurrentGameValue(second));

        req.setAttribute("isFinished", match.isFinished());

        if (match.isFinished()) {
            req.setAttribute("winnerName", match.getWinner().getName());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        UUID matchId = getUuidParam("uuid", req);
        String playerName = req.getParameter("playerName");


        TennisMatch tennisMatch = getOngoingMatch(matchId);

        TennisPlayer player = definePointWinner(tennisMatch, playerName);

        processWinningPoint(player, tennisMatch, matchId);

        putMatchAttributes(req, matchId, tennisMatch);

        forwardTo(PAGE_NAME, req, resp);
    }

    private void processWinningPoint(TennisPlayer player, TennisMatch tennisMatch, UUID matchId) {
        ongoingMatchesService.pointWonBy(matchId, player);

        if (tennisMatch.isFinished()) {
            saveMathResult(tennisMatch);
            ongoingMatchesService.remove(matchId);
        }
    }

    private TennisPlayer definePointWinner(TennisMatch tennisMatch, String winnerName) {
        TennisPlayer firstPlayer = tennisMatch.getFirstPlayer();
        if (firstPlayer.getName().equalsIgnoreCase(winnerName)) {
            return firstPlayer;
        }
        TennisPlayer secondPlayer = tennisMatch.getSecondPlayer();
        if (secondPlayer.getName().equalsIgnoreCase(winnerName)) {
            return secondPlayer;
        }
        throw new EntityNotFoundException("Player not found in this match: " + winnerName);
    }

    private void saveMathResult(TennisMatch tennisMatch) {
        Player firstPlayer = new Player(tennisMatch.getFirstPlayer().getName());
        Player secondPlayer = new Player(tennisMatch.getSecondPlayer().getName());
        Player winner = new Player(tennisMatch.getWinner().getName());
        Match match = new Match(
                firstPlayer,
                secondPlayer,
                winner
        );
        matchRepository.save(match);
    }
}
