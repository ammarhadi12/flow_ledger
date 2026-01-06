package com.flowledger.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class WorkflowRequest {
    
    @NotBlank(message = "Workflow name is required")
    @Size(max = 100, message = "Workflow name cannot exceed 100 characters")
    private String workflowName;
    
    @Size(max = 255, message = "Description cannot exceed 255 characters")
    private String description;
    
    @NotNull(message = "Created by user ID is required")
    private String createdBy;
    
    private List<TaskRequest> tasks;
    
    public WorkflowRequest() {}
    
    public WorkflowRequest(String workflowName, String description, String createdBy) {
        this.workflowName = workflowName;
        this.description = description;
        this.createdBy = createdBy;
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
    
    public List<TaskRequest> getTasks() {
        return tasks;
    }
    
    public void setTasks(List<TaskRequest> tasks) {
        this.tasks = tasks;
    }
}
