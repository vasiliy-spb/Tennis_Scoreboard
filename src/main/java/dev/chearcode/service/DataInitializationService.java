package dev.chearcode.service;

import dev.chearcode.repository.MatchRepository;
import dev.chearcode.util.TestDataInitializer;

public class DataInitializationService {
    private final MatchRepository matchRepository;
    private final TestDataInitializer testDataInitializer;

    public DataInitializationService(MatchRepository matchRepository, TestDataInitializer testDataInitializer) {
        this.matchRepository = matchRepository;
        this.testDataInitializer = testDataInitializer;
    }

    public boolean canInitialize(long maxMatchQuantity) {
        return matchRepository.countAll() < maxMatchQuantity;
    }

    public boolean initialize(int matchCount, TestDataInitializer.NameSet nameSet, int maxMatchQuantity) {
        long totalMatches = matchRepository.countAll();

        if (hasEnoughMatches(maxMatchQuantity, totalMatches)) {
            return false;
        }

        int creationCount = calculateCreationCount(matchCount, maxMatchQuantity, totalMatches);

        testDataInitializer.initialize(creationCount, nameSet);

        return true;
    }

    private boolean hasEnoughMatches(int maxMatchQuantity, long totalMatches) {
        return totalMatches >= maxMatchQuantity;
    }

    private int calculateCreationCount(int matchCount, long maxMatchQuantity, long totalMatches) {
        return (int) Math.min(matchCount, maxMatchQuantity - totalMatches);
    }
}
