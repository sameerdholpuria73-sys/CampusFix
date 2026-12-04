
package com.campusfix.dao;

import com.campusfix.model.Complaint;
import com.campusfix.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ComplaintDAO {

    // Submit a new complaint
    public int submitComplaint(Complaint complaint)
            throws Exception {

        String sql = """
            INSERT INTO complaints
            (user_id, title, category, location, description)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection connection =
                 DBConnection.getConnection();

             PreparedStatement statement =
                 connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS
                 )) {

            statement.setInt(1, complaint.getUserId());
            statement.setString(2, complaint.getTitle());
            statement.setString(3, complaint.getCategory());
            statement.setString(4, complaint.getLocation());
            statement.setString(5, complaint.getDescription());

            int rows = statement.executeUpdate();

            if (rows == 1) {
                try (ResultSet keys =
                         statement.getGeneratedKeys()) {

                    if (keys.next()) {
                        return keys.getInt(1);
                    }
                }
            }
        }

        return -1;
    }

    // Get complaints submitted by one student
    public List<Complaint> getComplaintsByUserId(int userId)
            throws Exception {

        List<Complaint> complaints = new ArrayList<>();

        String sql = """
            SELECT complaint_id, user_id, title,
                   category, location, description,
                   status, created_at
            FROM complaints
            WHERE user_id = ?
            ORDER BY created_at DESC
            """;

        try (Connection connection =
                 DBConnection.getConnection();

             PreparedStatement statement =
                 connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet result =
                     statement.executeQuery()) {

                while (result.next()) {

                    Complaint complaint = new Complaint(
                        result.getInt("complaint_id"),
                        result.getInt("user_id"),
                        result.getString("title"),
                        result.getString("category"),
                        result.getString("location"),
                        result.getString("description"),
                        result.getString("status"),
                        result.getTimestamp("created_at").toString()
                    );

                    complaints.add(complaint);
                }
            }
        }

        return complaints;
    }
}
