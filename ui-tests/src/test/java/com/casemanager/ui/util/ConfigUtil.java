package com.casemanager.ui.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigUtil {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = ConfigUtil.class.getClassLoader()
            .getResourceAsStream("config/test-config.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException("config/test-config.properties not found");
            }
            PROPERTIES.load(inputStream);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load UI test config", e);
        }
    }

    private ConfigUtil() {
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static long getLong(String key) {
        return Long.parseLong(get(key));
    }
}
