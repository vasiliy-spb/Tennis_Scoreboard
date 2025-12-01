package dev.chearcode.config;

import dev.chearcode.exception.InitializationException;

import java.util.function.Function;
import java.util.function.Supplier;

public enum ConfigurationKeys {
    MATCHES_PER_PAGE("matches.per.page", "10", Integer.class, Integer::parseInt),
    MAX_MATCH_QUANTITY("max.match.quantity", "300", Integer.class, Integer::parseInt);
    private final String key;
    private final Class<?> type;
    private final Supplier<?> source;

    <T> ConfigurationKeys(String key, String defaultValue, Class<T> type, Function<String, T> parser) {
        this.key = key;
        this.type = type;
        this.source = () -> parser.apply(defaultValue);
    }

    public String key() {
        return key;
    }

    public <T> T getDefaultTypedValue(Class<T> targetType) {
        if (!targetType.equals(type)) {
            throw new InitializationException("Type: %s is unsupported for key: %s\n".formatted(targetType, key));
        }
        return targetType.cast(source.get());
    }
}
