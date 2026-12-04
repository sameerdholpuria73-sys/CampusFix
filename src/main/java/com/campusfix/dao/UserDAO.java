package com.campusfix.dao;

import com.campusfix.util.DBConnection;
import com.campusfix.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserDAO {

    public boolean registerStudent(
            String fullName,
            String email,
            String password) throws Exception {

        // 1. Validate input
        if (fullName == null || fullName.trim().length() < 3) {
            throw new IllegalArgumentException(
                "Name must contain at least 3 characters."
            );
        }

        if (email == null ||
            !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            throw new IllegalArgumentException(
                "Please enter a valid email address."
            );
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                "Password must contain at least 8 characters."
            );
        }

        // 2. Hash password
        String hashedPassword =
            PasswordUtil.hashPassword(password);

        // 3. Insert student into database
        String sql = """
            INSERT INTO users
            (full_name, email, password_hash, role)
            VALUES (?, ?, ?, 'STUDENT')
            """;

        try (Connection connection =
                 DBConnection.getConnection();

             PreparedStatement statement =
                 connection.prepareStatement(sql)) {

            statement.setString(1, fullName.trim());
            statement.setString(2, email.trim().toLowerCase());
            statement.setString(3, hashedPassword);

            int rowsInserted = statement.executeUpdate();

            return rowsInserted == 1;

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                throw new IllegalArgumentException(
                    "This email is already registered."
                );
            }

            throw e;
        }
    }
}
