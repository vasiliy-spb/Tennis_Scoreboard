package dev.chearcode.servlet;

import dev.chearcode.repository.MatchRepository;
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
    private MatchRepository matchRepository;

    @Override
    protected void injectDependencies() {
        this.matchRepository = getBean(MatchRepository.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        forwardTo(PAGE_NAME, req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int matchCount = Integer.parseInt(req.getParameter("matchCount"));
        String nameSetParam = req.getParameter("nameSet");
        TestDataInitializer.NameSet nameSet = TestDataInitializer.NameSet.valueOf(nameSetParam);

        TestDataInitializer initializer = new TestDataInitializer(matchRepository);
        initializer.initialize(matchCount, nameSet);

        redirectTo(REDIRECT_SUB_PATH, Map.of(), req, resp);
    }
}
