package com.flowledger.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "workflows")
public class Workflow {
    
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "workflow_id", length = 36)
    private String workflowId;
    
    @NotBlank
    @Size(max = 150)
    @Column(name = "workflow_name", nullable = false)
    private String workflowName;
    
    @Size(max = 1000)
    @Column(name = "description")
    private String description;
    
    @Column(name = "is_active", columnDefinition = "TINYINT(1)")
    private Boolean isActive = true;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @OneToMany(mappedBy = "workflow", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<WorkflowStep> workflowSteps = new HashSet<>();
    
    @OneToMany(mappedBy = "workflow", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<Request> requests = new HashSet<>();

    @OneToMany(mappedBy = "workflow", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<WorkflowTask> tasks = new HashSet<>();
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    // Constructors
    public Workflow() {}
    
    public Workflow(String workflowName, String description, User createdBy) {
        this.workflowName = workflowName;
        this.description = description;
        this.createdBy = createdBy;
    }
    
    // Getters and Setters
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
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    public User getCreatedBy() {
        return createdBy;
    }
    
    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public Set<WorkflowStep> getWorkflowSteps() {
        return workflowSteps;
    }
    
    public void setWorkflowSteps(Set<WorkflowStep> workflowSteps) {
        this.workflowSteps = workflowSteps;
    }
    
    public Set<Request> getRequests() {
        return requests;
    }
    
    public void setRequests(Set<Request> requests) {
        this.requests = requests;
    }

    public Set<WorkflowTask> getTasks() {
        return tasks;
    }

    public void setTasks(Set<WorkflowTask> tasks) {
        this.tasks = tasks;
    }
    
    // Helper methods
    public int getTotalSteps() {
        return workflowSteps.size();
    }
    
    public int getActiveSteps() {
        return (int) workflowSteps.stream().filter(step -> step.getIsMandatory()).count();
    }
    
    
}

