package org.example.coursework.database;

public final class DatabaseConfig {
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/investments"
            + "?useUnicode=true"
            + "&characterEncoding=utf8"
            + "&serverTimezone=UTC";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    private DatabaseConfig() {
    }

    public static String getUrl() {
        return getSetting("coursework.db.url", "COURSEWORK_DB_URL", DEFAULT_URL);
    }

    public static String getUser() {
        return getSetting("coursework.db.user", "COURSEWORK_DB_USER", DEFAULT_USER);
    }

    public static String getPassword() {
        return getSetting("coursework.db.password", "COURSEWORK_DB_PASSWORD", DEFAULT_PASSWORD);
    }

    private static String getSetting(String propertyName, String environmentName, String defaultValue) {
        String propertyValue = System.getProperty(propertyName);
        if (propertyValue != null && !propertyValue.isBlank()) {
            return propertyValue;
        }

        String environmentValue = System.getenv(environmentName);
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue;
        }

        return defaultValue;
    }
}
