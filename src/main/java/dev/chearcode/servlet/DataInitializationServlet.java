package dev.chearcode.servlet;

import dev.chearcode.exception.InitializationException;
import dev.chearcode.service.DataInitializationService;
import dev.chearcode.util.TestDataInitializer;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

@WebServlet("/init-data")
public class DataInitializationServlet extends BaseServlet {
    private static final String PAGE_NAME = "init-data";
    private static final String REDIRECT_SUB_PATH = "matches";
    private static final int MAX_MATCH_QUANTITY = 3000;
    private DataInitializationService dataInitializationService;

    @Override
    protected void injectDependencies() {
        this.dataInitializationService = getBean(DataInitializationService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        boolean initialize = dataInitializationService.canInitialize(MAX_MATCH_QUANTITY);

        req.setAttribute("canInitialize", initialize);

        forwardTo(PAGE_NAME, req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String matchCountParam = req.getParameter("matchCount");
        String nameSetParam = req.getParameter("nameSet");

        int matchCount = getMatchCount(matchCountParam);
        TestDataInitializer.NameSet nameSet = parseNameSet(nameSetParam);

        boolean initialized = dataInitializationService.initialize(matchCount, nameSet, MAX_MATCH_QUANTITY);
        req.setAttribute("canInitialize", initialized);

        if (initialized) {
            redirectTo(REDIRECT_SUB_PATH, Map.of(), req, resp);
        } else {
            forwardTo(PAGE_NAME, req, resp);
        }
    }

    private int getMatchCount(String matchCountParam) {
        int count = parseMatchCountParam(matchCountParam);
        count = Math.max(count, 0);
        return Math.min(count, MAX_MATCH_QUANTITY);
    }

    private int parseMatchCountParam(String matchCountParam) {
        try {
            return Integer.parseInt(matchCountParam);
        } catch (NumberFormatException e) {
            throw new InitializationException("Incorrect match count parameter: " + matchCountParam);
        }
    }

    private TestDataInitializer.NameSet parseNameSet(String nameSetParam) {
        try {
            return TestDataInitializer.NameSet.valueOf(nameSetParam);
        } catch (NullPointerException | IllegalArgumentException e) {
            throw new InitializationException("Incorrect name set parameter: " + nameSetParam);
        }
    }
}
