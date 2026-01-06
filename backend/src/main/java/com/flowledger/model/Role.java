package com.flowledger.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.GenericGenerator;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
public class Role {
    
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "role_id", length = 36)
    private String roleId;
    
    @NotBlank
    @Size(max = 100)
    @Column(name = "role_name", nullable = false, unique = true)
    private String roleName;
    
    @Size(max = 500)
    @Column(name = "description")
    private String description;
    
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<UserRole> userRoles = new HashSet<>();
    
    @OneToMany(mappedBy = "approverRole", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<WorkflowStep> workflowSteps = new HashSet<>();
    
    // Constructors
    public Role() {}
    
    public Role(String roleName, String description) {
        this.roleName = roleName;
        this.description = description;
    }
    
    // Getters and Setters
    public String getRoleId() {
        return roleId;
    }
    
    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }
    
    public String getRoleName() {
        return roleName;
    }
    
    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Set<UserRole> getUserRoles() {
        return userRoles;
    }
    
    public void setUserRoles(Set<UserRole> userRoles) {
        this.userRoles = userRoles;
    }
    
    public Set<WorkflowStep> getWorkflowSteps() {
        return workflowSteps;
    }
    
    public void setWorkflowSteps(Set<WorkflowStep> workflowSteps) {
        this.workflowSteps = workflowSteps;
    }
    
    // Helper methods
    public Set<User> getUsers() {
        Set<User> users = new HashSet<>();
        userRoles.forEach(userRole -> users.add(userRole.getUser()));
        return users;
    }
    
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Role role = (Role) o;
        return roleName != null ? roleName.equals(role.roleName) : role.roleName == null;
    }
    
    public int hashCode() {
        return roleName != null ? roleName.hashCode() : 0;
    }
    
    // Helper methods for type conversion compatibility
    public Long getRoleIdAsLong() {
        if (roleId == null) return null;
        try {
            return Long.parseLong(roleId);
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    public void setRoleIdFromString(String roleIdStr) {
        if (roleIdStr != null) {
            this.roleId = roleIdStr;
        }
    }
}

