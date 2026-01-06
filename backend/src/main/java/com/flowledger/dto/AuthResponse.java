package com.flowledger.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AuthResponse {
    
    @NotBlank(message = "Token is required")
    private String token;
    
    @NotBlank(message = "User ID is required")
    private String userId;
    
    @NotBlank(message = "Username is required")
    private String username;
    
    @NotBlank(message = "Role is required")
    private String role;
    
    @NotBlank(message = "Message is required")
    private String message;
    
    private String error;

    public AuthResponse() {}

    public AuthResponse(String error) {
        this.error = error;
    }

    public AuthResponse(String token, String userId, String username, String role, String message) {
        this.token = token;
        this.userId = userId;
        this.username = username;
        this.role = role;
        this.message = message;
    }
    
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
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
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }

    public String getError() {
        return error;
    }
}
