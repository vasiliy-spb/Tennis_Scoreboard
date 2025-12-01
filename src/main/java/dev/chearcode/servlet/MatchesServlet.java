package dev.chearcode.servlet;

import dev.chearcode.dto.MatchesDto;
import dev.chearcode.service.PersistenceMatchService;
import dev.chearcode.service.PersistenceMatchServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/matches")
public class MatchesServlet extends BaseServlet {
    private static final String PAGE_NAME = "matches";
    private static final int MATCHES_PER_PAGE = 20;
    private PersistenceMatchService persistenceMatchService;

    @Override
    protected void injectDependencies() {
        this.persistenceMatchService = getBean(PersistenceMatchServiceImpl.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String filter = sanitizeInput(req.getParameter("filter_by_player_name"));
        String pageParam = req.getParameter("page");

        MatchesDto matchesDto = persistenceMatchService.getMatches(filter, MATCHES_PER_PAGE, pageParam);

        req.setAttribute("matches", matchesDto);

        forwardTo(PAGE_NAME, req, resp);
    }

    private String sanitizeInput(String input) {
        return input == null ? "" : input.trim();
    }
}
