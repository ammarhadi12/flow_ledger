package com.flowledger.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TaskRequest {
    
    @NotNull(message = "Workflow ID is required")
    private String workflowId;
    
    @NotBlank(message = "Task name is required")
    private String taskName;
    
    private String assignedTo;
    
    @NotNull(message = "Step order is required")
    private Integer stepOrder;
    
    public TaskRequest() {}
    
    public TaskRequest(String workflowId, String taskName, String assignedTo, Integer stepOrder) {
        this.workflowId = workflowId;
        this.taskName = taskName;
        this.assignedTo = assignedTo;
        this.stepOrder = stepOrder;
    }
    
    // Getters and Setters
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
    
    public Integer getStepOrder() {
        return stepOrder;
    }
    
    public void setStepOrder(Integer stepOrder) {
        this.stepOrder = stepOrder;
    }
}
