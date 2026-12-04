
package com.campusfix.dao;

import com.campusfix.model.Notification;
import com.campusfix.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
// import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class NotificationDAO {

    // 1. Create a notification
    public void createNotification(
            int userId,
            int complaintId,
            String message) throws SQLException {

        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Notification message cannot be empty."
            );
        }

        String sql =
            "INSERT INTO notifications " +
            "(user_id, complaint_id, message) " +
            "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, complaintId);
            ps.setString(3, message.trim());

            ps.executeUpdate();
        }
    }

    // 2. Get all notifications of a student
    public List<Notification> getNotificationsByUserId(int userId)
            throws SQLException {

        List<Notification> notifications = new ArrayList<>();

        String sql =
            "SELECT notification_id, user_id, complaint_id, " +
            "message, is_read, created_at " +
            "FROM notifications " +
            "WHERE user_id = ? " +
            "ORDER BY created_at DESC, notification_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Timestamp timestamp =
                        rs.getTimestamp("created_at");

                    notifications.add(new Notification(
                        rs.getInt("notification_id"),
                        rs.getInt("user_id"),
                        rs.getInt("complaint_id"),
                        rs.getString("message"),
                        rs.getBoolean("is_read"),
                        timestamp == null ? "" : timestamp.toString()
                    ));
                }
            }
        }

        return notifications;
    }

    // 3. Count unread notifications
    public int getUnreadCount(int userId) throws SQLException {

        String sql =
            "SELECT COUNT(*) FROM notifications " +
            "WHERE user_id = ? AND is_read = FALSE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    // 4. Mark one notification as read
    public boolean markAsRead(
            int notificationId,
            int userId) throws SQLException {

        String sql =
            "UPDATE notifications " +
            "SET is_read = TRUE " +
            "WHERE notification_id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notificationId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;
        }
    }

    // 5. Mark all notifications as read
    public int markAllAsRead(int userId) throws SQLException {

        String sql =
            "UPDATE notifications " +
            "SET is_read = TRUE " +
            "WHERE user_id = ? AND is_read = FALSE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            return ps.executeUpdate();
        }
    }
}
