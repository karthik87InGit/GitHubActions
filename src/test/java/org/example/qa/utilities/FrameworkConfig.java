package org.example.qa.utilities;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

public final class FrameworkConfig {
    private static final String RESOURCE = "/config/framework.properties";
    private static final Properties DEFAULTS = loadDefaults();

    private FrameworkConfig() {
    }

    public static String getRequired(String key) {
        String value = System.getProperty(key, DEFAULTS.getProperty(key));
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing configuration value for " + key + " in " + RESOURCE);
        }
        return value.strip();
    }

    private static Properties loadDefaults() {
        Properties defaults = new Properties();
        try (InputStream input = FrameworkConfig.class.getResourceAsStream(RESOURCE)) {
            if (input == null) {
                throw new IllegalStateException("Configuration resource not found: " + RESOURCE);
            }
            defaults.load(input);
            return defaults;
        } catch (IOException exception) {
            throw new UncheckedIOException("Unable to load " + RESOURCE, exception);
        }
    }
}
