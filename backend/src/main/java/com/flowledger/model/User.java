package com.flowledger.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "user_id", length = 36)
    private String userId;
    
    @NotBlank
    @Size(max = 150)
    @Column(name = "full_name", nullable = false)
    private String fullName;
    
    @NotBlank
    @Email
    @Size(max = 150)
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    
    @NotBlank
    @Size(max = 255)
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", columnDefinition = "ENUM('ACTIVE', 'INACTIVE', 'LOCKED')")
    private UserStatus status = UserStatus.ACTIVE;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<UserRole> userRoles = new HashSet<>();
    
    @OneToMany(mappedBy = "requestedBy", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<Request> requests = new HashSet<>();
    
    @OneToMany(mappedBy = "performedBy", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<AuditLog> auditLogs = new HashSet<>();
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<Notification> notifications = new HashSet<>();
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    public enum UserStatus {
        ACTIVE, INACTIVE, LOCKED
    }
    
    // Constructors
    public User() {}
    
    public User(String fullName, String email, String passwordHash) {
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
    }
    
    // Getters and Setters
    public String getUserId() {
        return userId;
    }
    
    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    // Legacy methods for backward compatibility
    public Long getUserIdAsLong() {
        if (userId == null) return null;
        try {
            return Long.parseLong(userId);
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    public void setUserIdFromLong(Long userId) {
        if (userId != null) {
            this.userId = userId.toString();
        }
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPasswordHash() {
        return passwordHash;
    }
    
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
    
    public UserStatus getStatus() {
        return status;
    }
    
    public void setStatus(UserStatus status) {
        this.status = status;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public Set<UserRole> getUserRoles() {
        return userRoles;
    }
    
    public void setUserRoles(Set<UserRole> userRoles) {
        this.userRoles = userRoles;
    }
    
    public Set<Request> getRequests() {
        return requests;
    }
    
    public void setRequests(Set<Request> requests) {
        this.requests = requests;
    }
    
    public Set<AuditLog> getAuditLogs() {
        return auditLogs;
    }
    
    public void setAuditLogs(Set<AuditLog> auditLogs) {
        this.auditLogs = auditLogs;
    }
    
    public Set<Notification> getNotifications() {
        return notifications;
    }
    
    public void setNotifications(Set<Notification> notifications) {
        this.notifications = notifications;
    }
    
    // Helper methods
    public Set<Role> getRoles() {
        Set<Role> roles = new HashSet<>();
        userRoles.forEach(userRole -> roles.add(userRole.getRole()));
        return roles;
    }
    
    public boolean hasRole(String roleName) {
        return getRoles().stream()
                .anyMatch(role -> role.getRoleName().equalsIgnoreCase(roleName));
    }
    
    public boolean isAdmin() {
        return hasRole("Admin");
    }
    
    public boolean isManager() {
        return hasRole("Manager");
    }
    
    public boolean isEmployee() {
        return hasRole("Employee");
    }
    
    // Alias methods for service layer compatibility
    public String getUsername() {
        return getFullName();
    }
    
    public void setUsername(String username) {
        setFullName(username);
    }
    
    public Role getRole() {
        // Return first role if exists, null otherwise
        Set<Role> roles = getRoles();
        return roles.isEmpty() ? null : roles.iterator().next();
    }
    
    public void setRole(Role role) {
        // Clear existing roles and add the new one
        userRoles.clear();
        if (role != null) {
            UserRole userRole = new UserRole();
            userRole.setUser(this);
            userRole.setRole(role);
            userRoles.add(userRole);
        }
    }
    

}

