
package com.campusfix.model;

public class Notification {

    private int notificationId;
    private int userId;
    private int complaintId;
    private String message;
    private boolean isRead;
    private String createdAt;

    public Notification(
            int notificationId,
            int userId,
            int complaintId,
            String message,
            boolean isRead,
            String createdAt) {

        this.notificationId = notificationId;
        this.userId = userId;
        this.complaintId = complaintId;
        this.message = message;
        this.isRead = isRead;
        this.createdAt = createdAt;
    }

    public int getNotificationId() {
        return notificationId;
    }

    public int getUserId() {
        return userId;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public String getMessage() {
        return message;
    }

    public boolean isRead() {
        return isRead;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
