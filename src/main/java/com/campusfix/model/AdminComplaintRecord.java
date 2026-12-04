
package com.campusfix.model;

public class AdminComplaintRecord {

    private int complaintId;
    private int studentId;
    private String studentName;
    private String title;
    private String category;
    private String location;
    private String status;
    private String createdAt;

    public AdminComplaintRecord(
            int complaintId,
            int studentId,
            String studentName,
            String title,
            String category,
            String location,
            String status,
            String createdAt) {

        this.complaintId = complaintId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.title = title;
        this.category = category;
        this.location = location;
        this.status = status;
        this.createdAt = createdAt;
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

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
