
package com.campusfix.dao;

import com.campusfix.model.User;
import com.campusfix.util.DBConnection;
import com.campusfix.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthDAO {

    public User loginStudent(String email, String password) {
        return loginByRole(email, password, "STUDENT");
    }

    public User loginAdmin(String email, String password) {
        return loginByRole(email, password, "ADMIN");
    }

    private User loginByRole(String email, String password, String role) {

        String sql = "SELECT user_id, full_name, email, password_hash, role " +
                     "FROM users WHERE email = ? AND role = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, role);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    String storedHash = rs.getString("password_hash");

                    if (PasswordUtil.verifyPassword(password, storedHash)) {
                        return new User(
                            rs.getInt("user_id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            rs.getString("role")
                        );
                    }
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
