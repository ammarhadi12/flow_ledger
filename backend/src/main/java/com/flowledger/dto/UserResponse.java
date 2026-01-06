package com.flowledger.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class UserResponse {
    
    @NotNull(message = "User ID is required")
    private String userId;
    
    @NotBlank(message = "Username is required")
    private String username;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    @NotBlank(message = "Role is required")
    private String role;
    
    @NotNull(message = "Role ID is required")
    private String roleId;
    
    @NotNull(message = "Created date is required")
    private LocalDateTime createdAt;
    
    private String error;

    public UserResponse() {}

    public UserResponse(String error) {
        this.error = error;
    }

    public UserResponse(String userId, String username, String email, String role, String roleId, LocalDateTime createdAt) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.role = role;
        this.roleId = roleId;
        this.createdAt = createdAt;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public String getRoleId() {
        return roleId;
    }
    
    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getError() {
        return error;
    }
}
