package com.minishop.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConfig {

    public static final String JDBC_URL = "jdbc:mysql://localhost:3306/minishop?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC&useSSL=false";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("MySQL JDBC driver not found on classpath", e);
        }
    }

    private static String envOrPropOrDefault(String envKey, String propKey, String defaultValue) {
        String v = System.getenv(envKey);
        if (v != null && !v.isBlank())
            return v;

        v = System.getProperty(propKey);
        if (v != null && !v.isBlank())
            return v;

        return defaultValue;
    }

    public static Connection getConnection() throws SQLException {
        String user = envOrPropOrDefault("MINISHOP_DB_USER", "minishop.db.user", "minishop");
        String pass = envOrPropOrDefault("MINISHOP_DB_PASSWORD", "minishop.db.password", "");
        if (pass == null || pass.isBlank()) {
            throw new IllegalStateException("DB password is missing. Set MINISHOP_DB_PASSWORD or -Dminishop.db.password.");
        }
        return DriverManager.getConnection(JDBC_URL, user, pass);
    }
}
