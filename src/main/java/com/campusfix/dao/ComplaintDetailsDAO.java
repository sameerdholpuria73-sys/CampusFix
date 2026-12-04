
package com.campusfix.dao;

import com.campusfix.model.ComplaintDetails;
import com.campusfix.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ComplaintDetailsDAO {

    public ComplaintDetails getComplaintDetails(int complaintId)
            throws SQLException {

        String sql =
            "SELECT c.complaint_id, c.user_id, " +
            "u.full_name, u.email, " +
            "c.title, c.category, c.location, " +
            "c.description, c.status, " +
            "c.created_at, c.updated_at " +
            "FROM complaints c " +
            "INNER JOIN users u ON c.user_id = u.user_id " +
            "WHERE c.complaint_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new ComplaintDetails(
                        rs.getInt("complaint_id"),
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getString("location"),
                        rs.getString("description"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toString(),
                        rs.getTimestamp("updated_at").toString()
                    );
                }
            }
        }

        return null;
    }
}
