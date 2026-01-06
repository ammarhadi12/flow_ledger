package com.flowledger.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

public class WorkflowResponse {
    
    @NotNull(message = "Workflow ID is required")
    private String workflowId;
    
    @NotBlank(message = "Workflow name is required")
    private String workflowName;
    
    private String description;
    
    @NotNull(message = "Created by user ID is required")
    private String createdBy;
    
    @NotBlank(message = "Created by username is required")
    private String createdByUsername;
    
    @NotNull(message = "Created date is required")
    private LocalDateTime createdAt;
    
    private List<TaskResponse> tasks;
    
    private String error;

    public WorkflowResponse() {}

    public WorkflowResponse(String error) {
        this.error = error;
    }

    public WorkflowResponse(String workflowId, String workflowName, String description, 
                           String createdBy, String createdByUsername, LocalDateTime createdAt) {
        this.workflowId = workflowId;
        this.workflowName = workflowName;
        this.description = description;
        this.createdBy = createdBy;
        this.createdByUsername = createdByUsername;
        this.createdAt = createdAt;
    }
    
    public String getWorkflowId() {
        return workflowId;
    }
    
    public void setWorkflowId(String workflowId) {
        this.workflowId = workflowId;
    }
    
    public String getWorkflowName() {
        return workflowName;
    }
    
    public void setWorkflowName(String workflowName) {
        this.workflowName = workflowName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCreatedBy() {
        return createdBy;
    }
    
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
    
    public String getCreatedByUsername() {
        return createdByUsername;
    }
    
    public void setCreatedByUsername(String createdByUsername) {
        this.createdByUsername = createdByUsername;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public List<TaskResponse> getTasks() {
        return tasks;
    }
    
    public void setTasks(List<TaskResponse> tasks) {
        this.tasks = tasks;
    }

    public String getError() {
        return error;
    }
}
