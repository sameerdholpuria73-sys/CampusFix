
package com.campusfix.model;

public class ComplaintDetails {

    private int complaintId;
    private int studentId;

    private String studentName;
    private String studentEmail;

    private String title;
    private String category;
    private String location;
    private String description;

    private String status;
    private String createdAt;
    private String updatedAt;

    public ComplaintDetails(
            int complaintId,
            int studentId,
            String studentName,
            String studentEmail,
            String title,
            String category,
            String location,
            String description,
            String status,
            String createdAt,
            String updatedAt) {

        this.complaintId = complaintId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.title = title;
        this.category = category;
        this.location = location;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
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

    public String getUpdatedAt() {
        return updatedAt;
    }
}
