package com.flowledger.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class ApprovalResponse {
    
    @NotNull(message = "Approval ID is required")
    private String approvalId;
    
    @NotNull(message = "Task ID is required")
    private String taskId;
    
    @NotNull(message = "Task name is required")
    private String taskName;
    
    @NotNull(message = "Approved by user ID is required")
    private String approvedBy;
    
    @NotBlank(message = "Approved by username is required")
    private String approvedByUsername;
    
    @NotBlank(message = "Approval status is required")
    private String approvalStatus;
    
    private String comments;
    
    @NotNull(message = "Approved date is required")
    private LocalDateTime approvedAt;
    
    private String error;

    public ApprovalResponse() {}

    public ApprovalResponse(String error) {
        this.error = error;
    }
    
    public ApprovalResponse(String approvalId, String taskId, String taskName, String approvedBy,
                           String approvedByUsername, String approvalStatus, String comments,
                           LocalDateTime approvedAt) {
        this.approvalId = approvalId;
        this.taskId = taskId;
        this.taskName = taskName;
        this.approvedBy = approvedBy;
        this.approvedByUsername = approvedByUsername;
        this.approvalStatus = approvalStatus;
        this.comments = comments;
        this.approvedAt = approvedAt;
    }
    
    // Getters and Setters
    public String getApprovalId() {
        return approvalId;
    }
    
    public void setApprovalId(String approvalId) {
        this.approvalId = approvalId;
    }
    
    public String getTaskId() {
        return taskId;
    }
    
    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }
    
    public String getTaskName() {
        return taskName;
    }
    
    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }
    
    public String getApprovedBy() {
        return approvedBy;
    }
    
    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }
    
    public String getApprovedByUsername() {
        return approvedByUsername;
    }
    
    public void setApprovedByUsername(String approvedByUsername) {
        this.approvedByUsername = approvedByUsername;
    }
    
    public String getApprovalStatus() {
        return approvalStatus;
    }
    
    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }
    
    public String getComments() {
        return comments;
    }
    
    public void setComments(String comments) {
        this.comments = comments;
    }
    
    public LocalDateTime getApprovedAt() {
        return approvedAt;
    }
    
    public void setApprovedAt(LocalDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }

    public String getError() {
        return error;
    }
}
