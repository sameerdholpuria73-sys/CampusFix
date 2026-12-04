
package com.campusfix.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Arrays;
import java.io.Console;

public class AdminSetup {

    public static void main(String[] args) {

        Console console = System.console();

        if (console == null) {
            System.out.println("Please run this program in a real terminal.");
            return;
        }

        String name = console.readLine("Admin Name: ");
        String email = console.readLine("Admin Email: ");
        char[] passwordChars = console.readPassword("Admin Password: ");

        String password = new String(passwordChars);
        Arrays.fill(passwordChars, '\0');

        if (password.length() < 8) {
            System.out.println("Password must be at least 8 characters.");
            return;
        }

        try {
            String hash = PasswordUtil.hashPassword(password);

            try (Connection con = DBConnection.getConnection()) {

                String checkSql = "SELECT user_id FROM users WHERE email = ?";

                try (PreparedStatement check = con.prepareStatement(checkSql)) {
                    check.setString(1, email);

                    try (ResultSet rs = check.executeQuery()) {

                        if (rs.next()) {
                            String updateSql =
                                "UPDATE users SET full_name=?, password_hash=?, role='ADMIN' WHERE email=?";

                            try (PreparedStatement update =
                                     con.prepareStatement(updateSql)) {

                                update.setString(1, name);
                                update.setString(2, hash);
                                update.setString(3, email);
                                update.executeUpdate();
                            }

                        } else {
                            String insertSql =
                                "INSERT INTO users(full_name,email,password_hash,role) VALUES(?,?,?,'ADMIN')";

                            try (PreparedStatement insert =
                                     con.prepareStatement(insertSql)) {

                                insert.setString(1, name);
                                insert.setString(2, email);
                                insert.setString(3, hash);
                                insert.executeUpdate();
                            }
                        }
                    }
                }
            }

            System.out.println("Admin account created/updated successfully!");

        } catch (Exception e) {
            System.out.println("Admin setup failed: " + e.getMessage());
        } finally {
            password = null;
        }
    }
}
