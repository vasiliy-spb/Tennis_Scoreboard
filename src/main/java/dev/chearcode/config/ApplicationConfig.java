package dev.chearcode.config;

import dev.chearcode.exception.InitializationException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApplicationConfig {
    private static final String CONFIG_FILE = "application.properties";
    private final Properties properties;

    private ApplicationConfig() {
        this.properties = new Properties();
        loadProperties();
    }

    public static ApplicationConfig getInstance() {
        return Holder.INSTANCE;
    }

    public String getStringProperty(ConfigurationKeys configKey) {
        return properties.getProperty(configKey.key(), configKey.getDefaultTypedValue(String.class));
    }

    public int getIntProperty(ConfigurationKeys configKey) {
        try {
            return Integer.parseInt(properties.getProperty(configKey.key()));
        } catch (NullPointerException | NumberFormatException e) {
            return configKey.getDefaultTypedValue(int.class);
        }
    }

    private void loadProperties() {
        try (InputStream inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(CONFIG_FILE)) {

            if (inputStream == null) {
                throw new InitializationException("Config file not found: " + CONFIG_FILE);
            }

            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static final class Holder {
        private static final ApplicationConfig INSTANCE = new ApplicationConfig();
    }
}
