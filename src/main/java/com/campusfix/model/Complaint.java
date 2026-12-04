
package com.campusfix.model;

public class Complaint {

    private int complaintId;
    private int userId;
    private String title;
    private String category;
    private String location;
    private String description;
    private String status;
    private String createdAt;

    public Complaint(
            int userId,
            String title,
            String category,
            String location,
            String description) {

        this.userId = userId;
        this.title = title;
        this.category = category;
        this.location = location;
        this.description = description;
        this.status = "PENDING";
    }

    // Constructor for complaints retrieved from MySQL
    public Complaint(
            int complaintId,
            int userId,
            String title,
            String category,
            String location,
            String description,
            String status,
            String createdAt) {

        this.complaintId = complaintId;
        this.userId = userId;
        this.title = title;
        this.category = category;
        this.location = location;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public int getUserId() {
        return userId;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
