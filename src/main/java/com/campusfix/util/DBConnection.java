
package com.campusfix.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        getRequiredEnv("CAMPUSFIX_DB_URL");

    private static final String USER =
        getRequiredEnv("CAMPUSFIX_DB_USER");

    private static final String PASSWORD =
        getRequiredEnv("CAMPUSFIX_DB_PASSWORD");

    private static String getRequiredEnv(String name) {
        String value = System.getenv(name);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                "Missing environment variable: " + name
            );
        }

        return value;
    }

    public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(
            URL,
            USER,
            PASSWORD
        );
    }
}
