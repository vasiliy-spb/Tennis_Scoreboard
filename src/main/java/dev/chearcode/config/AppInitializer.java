package dev.chearcode.config;

import dev.chearcode.repository.MatchRepository;
import dev.chearcode.repository.MatchRepositoryImpl;
import dev.chearcode.service.MatchService;
import dev.chearcode.service.OngoingMatchesService;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContextListener.super.contextInitialized(sce);

        HibernateManager.init();

        MatchRepository matchRepository = new MatchRepositoryImpl();
        sce.getServletContext().setAttribute(ContextAttribute.MATCH_REPOSITORY, matchRepository);

        OngoingMatchesService ongoingMatchesService = new OngoingMatchesService();
        sce.getServletContext().setAttribute(ContextAttribute.ONGOING_MATCH_SERVICE, ongoingMatchesService);

        MatchService matchService = new MatchService(matchRepository, ongoingMatchesService);
        sce.getServletContext().setAttribute(ContextAttribute.MATCH_SERVICE, matchService);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        HibernateManager.closeSessionFactory();
    }
}
