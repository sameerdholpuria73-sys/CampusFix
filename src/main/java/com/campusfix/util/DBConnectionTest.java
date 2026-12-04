
package com.campusfix.util;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnectionTest {

    public static void main(String[] args) {

        System.out.println(
            "CampusFix Database Connection Test"
        );

        try (Connection connection =
                 DBConnection.getConnection()) {

            if (connection != null &&
                !connection.isClosed()) {

                System.out.println(
                    "SUCCESS: MySQL connected successfully!"
                );

                System.out.println(
                    "Database: " + connection.getCatalog()
                );
            }

        } catch (SQLException e) {

            System.out.println(
                "ERROR: Database connection failed!"
            );

            System.out.println(e.getMessage());
        }
    }
}
