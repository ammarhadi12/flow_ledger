package com.flowledger.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

public class TaskResponse {
    
    @NotNull(message = "Task ID is required")
    private String taskId;
    
    @NotNull(message = "Workflow ID is required")
    private String workflowId;
    
    @NotBlank(message = "Task name is required")
    private String taskName;
    
    private String assignedTo;
    private String assignedToUsername;
    
    @NotNull(message = "Step order is required")
    private Integer stepOrder;
    
    @NotBlank(message = "Status is required")
    private String status;
    
    @NotNull(message = "Created date is required")
    private LocalDateTime createdAt;
    
    @NotNull(message = "Updated date is required")
    private LocalDateTime updatedAt;
    
    private List<ApprovalResponse> approvals;
    
    private String error;

    public TaskResponse() {}

    public TaskResponse(String error) {
        this.error = error;
    }

    public TaskResponse(String taskId, String workflowId, String taskName, String assignedTo, 
                       String assignedToUsername, Integer stepOrder, String status,
                       LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.taskId = taskId;
        this.workflowId = workflowId;
        this.taskName = taskName;
        this.assignedTo = assignedTo;
        this.assignedToUsername = assignedToUsername;
        this.stepOrder = stepOrder;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    
    // Getters and Setters
    public String getTaskId() {
        return taskId;
    }
    
    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }
    
    public String getWorkflowId() {
        return workflowId;
    }
    
    public void setWorkflowId(String workflowId) {
        this.workflowId = workflowId;
    }
    
    public String getTaskName() {
        return taskName;
    }
    
    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }
    
    public String getAssignedTo() {
        return assignedTo;
    }
    
    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }
    
    public String getAssignedToUsername() {
        return assignedToUsername;
    }
    
    public void setAssignedToUsername(String assignedToUsername) {
        this.assignedToUsername = assignedToUsername;
    }
    
    public Integer getStepOrder() {
        return stepOrder;
    }
    
    public void setStepOrder(Integer stepOrder) {
        this.stepOrder = stepOrder;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public List<ApprovalResponse> getApprovals() {
        return approvals;
    }
    
    public void setApprovals(List<ApprovalResponse> approvals) {
        this.approvals = approvals;
    }

    public String getError() {
        return error;
    }
}
