package dev.chearcode.servlet;

import dev.chearcode.dto.OngoingMatchDto;
import dev.chearcode.exception.ValidationException;
import dev.chearcode.service.MatchService;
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
    private MatchService matchService;

    @Override
    protected void injectDependencies() {
        this.matchService = getBean(MatchService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        UUID uuid = getUuidParam("uuid", req);

        OngoingMatchDto matchDto = matchService.getOngoingMatch(uuid);

        req.setAttribute("match", matchDto);

        forwardTo(PAGE_NAME, req, resp);
    }

    private UUID getUuidParam(String uuid, HttpServletRequest req) {
        String matchIdString = req.getParameter(uuid);
        UuidValidator.validate(matchIdString);
        return UUID.fromString(matchIdString);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        UUID matchId = getUuidParam("uuid", req);
        String playerName = req.getParameter("playerName");

        validate(playerName);

        OngoingMatchDto matchDto = matchService.processWinningPoint(playerName, matchId);

        req.setAttribute("match", matchDto);

        forwardTo(PAGE_NAME, req, resp);
    }

    private void validate(String playerName) {
        if (playerName == null || playerName.isBlank()) {
            throw new ValidationException("Player name is blank.");
        }
    }
}
