package com.flowledger.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ApprovalRequest {
    
    @NotNull(message = "Task ID is required")
    private String taskId;
    
    private String comments;

    public ApprovalRequest() {}

    public ApprovalRequest(String taskId, String comments) {
        this.taskId = taskId;
        this.comments = comments;
    }
    
    public String getTaskId() {
        return taskId;
    }
    
    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }
    
    public String getComments() {
        return comments;
    }
    
    public void setComments(String comments) {
        this.comments = comments;
    }
}
