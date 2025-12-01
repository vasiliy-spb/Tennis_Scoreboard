package dev.chearcode.servlet;

import dev.chearcode.config.ApplicationConfig;
import dev.chearcode.config.ConfigurationKeys;
import dev.chearcode.dto.MatchesDto;
import dev.chearcode.service.PersistenceMatchService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/matches")
public class MatchesServlet extends BaseServlet {
    private static final String PAGE_NAME = "matches";
    private int matchesPerPage;
    private PersistenceMatchService persistenceMatchService;

    @Override
    protected void injectDependencies() {
        this.persistenceMatchService = getBean(PersistenceMatchService.class);
        ApplicationConfig applicationConfig = getBean(ApplicationConfig.class);
        this.matchesPerPage = applicationConfig.getIntProperty(ConfigurationKeys.MATCHES_PER_PAGE);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String filter = sanitizeInput(req.getParameter("filter_by_player_name"));
        String pageParam = req.getParameter("page");

        MatchesDto matchesDto = persistenceMatchService.getMatches(filter, matchesPerPage, pageParam);

        req.setAttribute("matches", matchesDto);

        forwardTo(PAGE_NAME, req, resp);
    }

    private String sanitizeInput(String input) {
        return input == null ? "" : input.trim();
    }
}
