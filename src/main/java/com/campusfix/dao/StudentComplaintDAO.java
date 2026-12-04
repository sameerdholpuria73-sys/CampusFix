
package com.campusfix.dao;

import com.campusfix.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentComplaintDAO {

    public static class TrackingRecord {
        private final String status;
        private final String remarks;
        private final String updatedBy;
        private final String createdAt;

        public TrackingRecord(String status, String remarks,
                              String updatedBy, String createdAt) {
            this.status = status;
            this.remarks = remarks;
            this.updatedBy = updatedBy;
            this.createdAt = createdAt;
        }

        public String getStatus() { return status; }
        public String getRemarks() { return remarks; }
        public String getUpdatedBy() { return updatedBy; }
        public String getCreatedAt() { return createdAt; }
    }

    public boolean belongsToStudent(int complaintId, int studentId) {

        String sql = "SELECT complaint_id FROM complaints " +
                     "WHERE complaint_id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);
            ps.setInt(2, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<TrackingRecord> getComplaintTimeline(
            int complaintId, int studentId) {

        List<TrackingRecord> timeline = new ArrayList<>();

        String sql = """
            SELECT event_status, remarks, updated_by, event_time
            FROM (
                SELECT
                    'SUBMITTED' AS event_status,
                    'Complaint submitted successfully' AS remarks,
                    u.full_name AS updated_by,
                    c.created_at AS event_time,
                    0 AS sort_order,
                    c.complaint_id AS complaint_id
                FROM complaints c
                JOIN users u ON c.user_id = u.user_id

                UNION ALL

                SELECT
                    cu.status AS event_status,
                    cu.remarks AS remarks,
                    u.full_name AS updated_by,
                    cu.created_at AS event_time,
                    cu.update_id AS sort_order,
                    cu.complaint_id AS complaint_id
                FROM complaint_updates cu
                JOIN users u ON cu.updated_by = u.user_id
            ) AS events
            WHERE complaint_id = ?
            ORDER BY event_time ASC, sort_order ASC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Verify ownership and retrieve timeline in one query.
            String ownershipSql =
                "SELECT user_id FROM complaints WHERE complaint_id = ?";

            try (PreparedStatement ownership =
                     con.prepareStatement(ownershipSql)) {

                ownership.setInt(1, complaintId);

                try (ResultSet owner = ownership.executeQuery()) {
                    if (!owner.next() || owner.getInt("user_id") != studentId) {
                        return timeline;
                    }
                }
            }

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Timestamp timestamp = rs.getTimestamp("event_time");

                    timeline.add(new TrackingRecord(
                        rs.getString("event_status"),
                        rs.getString("remarks"),
                        rs.getString("updated_by"),
                        timestamp == null ? "" : timestamp.toString()
                    ));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return timeline;
    }
}
