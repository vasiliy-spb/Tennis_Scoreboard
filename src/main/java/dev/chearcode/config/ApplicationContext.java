package dev.chearcode.config;

import dev.chearcode.exception.BeanNotFoundException;
import dev.chearcode.mapper.DtoModelMatchMapper;
import dev.chearcode.mapper.DtoModelPlayerMapper;
import dev.chearcode.mapper.EntityDtoMatchMapper;
import dev.chearcode.mapper.ModelEntityMatchMapper;
import dev.chearcode.repository.MatchRepository;
import dev.chearcode.repository.MatchRepositoryImpl;
import dev.chearcode.service.*;
import dev.chearcode.util.TestDataInitializer;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ApplicationContext {
    private final Map<Class<?>, Object> beans = new ConcurrentHashMap<>();

    private ApplicationContext() {
        initializeBeans();
    }

    public static ApplicationContext getInstance() {
        return Holder.INSTANCE;
    }

    public <T> T getBean(Class<T> beanClass) {
        if (!beans.containsKey(beanClass)) {
            throw new BeanNotFoundException("Bean not found for: " + beanClass);
        }

        return beanClass.cast(beans.get(beanClass));
    }

    public <T> void registerBean(Class<T> beanClass, T beanInstance) {
        beans.put(beanClass, beanInstance);
    }

    public void shutdown() {
        HibernateManager.closeSessionFactory();
        beans.clear();
    }

    private void initializeBeans() {
        HibernateManager.init();

        ApplicationConfig applicationConfig = ApplicationConfig.getInstance();
        registerBean(ApplicationConfig.class, applicationConfig);

        MatchRepository matchRepository = new MatchRepositoryImpl();
        registerBean(MatchRepository.class, matchRepository);

        OngoingMatchStorage ongoingMatchStorage = new InMemoryOngoingMatchStorage();
        registerBean(OngoingMatchStorage.class, ongoingMatchStorage);

        TestDataInitializer testDataInitializer = new TestDataInitializer(matchRepository);
        registerBean(TestDataInitializer.class, testDataInitializer);

        PersistenceMatchService persistenceMatchService = new PersistenceMatchServiceImpl(
                matchRepository,
                ModelEntityMatchMapper.INSTANCE,
                EntityDtoMatchMapper.INSTANCE
        );
        registerBean(PersistenceMatchService.class, persistenceMatchService);

        OngoingMatchService ongoingMatchService = new OngoingMatchServiceImpl(
                ongoingMatchStorage,
                persistenceMatchService,
                DtoModelMatchMapper.INSTANCE,
                DtoModelPlayerMapper.INSTANCE
        );
        registerBean(OngoingMatchService.class, ongoingMatchService);

        DataInitializationService dataInitializationService =
                new DataInitializationService(matchRepository, testDataInitializer);
        registerBean(DataInitializationService.class, dataInitializationService);

        try (ValidatorFactory validatorFactory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = validatorFactory.getValidator();
            registerBean(Validator.class, validator);
        }
    }

    private static class Holder {
        private static final ApplicationContext INSTANCE = new ApplicationContext();
    }
}
