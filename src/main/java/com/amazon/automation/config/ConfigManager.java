package com.amazon.automation.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static ConfigManager instance;
    private final Properties properties = new Properties();

    // Private constructor to enforce singleton
    private ConfigManager() {
        try (InputStream input = new FileInputStream("src/test/resources/config.properties")) {
            properties.load(input);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file.", e);
        }
    }

    // Thread-safe singleton instance
    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }

    // Generic property getter
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value != null) return value;
        else throw new RuntimeException("Property " + key + " not found in config.properties");
    }

    // Specific getters for convenience
    public String getBrowser() {
        return getProperty("browser");
    }

    public String getBaseUrl() {
        return getProperty("baseUrl");
    }

    public long getImplicitWait() {
        return Long.parseLong(getProperty("implicitWait"));
    }

    public long getExplicitWait() {
        return Long.parseLong(getProperty("explicitWait"));
    }
}