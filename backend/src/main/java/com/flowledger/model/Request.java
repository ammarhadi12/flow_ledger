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
@Table(name = "requests")
public class Request {
    
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "request_id", length = 36)
    private String requestId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workflow_id")
    private Workflow workflow;
    
    @NotBlank
    @Size(max = 200)
    @Column(name = "title", nullable = false)
    private String title;
    
    @Size(max = 2000)
    @Column(name = "description")
    private String description;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requested_by")
    private User requestedBy;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", columnDefinition = "ENUM('DRAFT', 'SUBMITTED', 'IN_PROGRESS', 'APPROVED', 'REJECTED', 'CANCELLED')")
    private RequestStatus status = RequestStatus.DRAFT;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "request", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<RequestStep> requestSteps = new HashSet<>();
    
    @OneToMany(mappedBy = "request", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<RequestAttachment> requestAttachments = new HashSet<>();
    
    @OneToMany(mappedBy = "request", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<RequestComment> requestComments = new HashSet<>();
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public enum RequestStatus {
        DRAFT, SUBMITTED, IN_PROGRESS, APPROVED, REJECTED, CANCELLED
    }
    
    // Constructors
    public Request() {}
    
    public Request(String title, String description, User requestedBy) {
        this.title = title;
        this.description = description;
        this.requestedBy = requestedBy;
    }
    
    // Getters and Setters
    public String getRequestId() {
        return requestId;
    }
    
    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }
    
    public Workflow getWorkflow() {
        return workflow;
    }
    
    public void setWorkflow(Workflow workflow) {
        this.workflow = workflow;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public User getRequestedBy() {
        return requestedBy;
    }
    
    public void setRequestedBy(User requestedBy) {
        this.requestedBy = requestedBy;
    }
    
    public RequestStatus getStatus() {
        return status;
    }
    
    public void setStatus(RequestStatus status) {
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
    
    public Set<RequestStep> getRequestSteps() {
        return requestSteps;
    }
    
    public void setRequestSteps(Set<RequestStep> requestSteps) {
        this.requestSteps = requestSteps;
    }
    
    public Set<RequestAttachment> getRequestAttachments() {
        return requestAttachments;
    }
    
    public void setRequestAttachments(Set<RequestAttachment> requestAttachments) {
        this.requestAttachments = requestAttachments;
    }
    
    public Set<RequestComment> getRequestComments() {
        return requestComments;
    }
    
    public void setRequestComments(Set<RequestComment> requestComments) {
        this.requestComments = requestComments;
    }
    
    // Helper methods
    public String getWorkflowName() {
        return workflow != null ? workflow.getWorkflowName() : null;
    }
    
    public String getRequestedByName() {
        return requestedBy != null ? requestedBy.getFullName() : null;
    }
    
    public boolean isPending() {
        return status == RequestStatus.DRAFT || status == RequestStatus.SUBMITTED || status == RequestStatus.IN_PROGRESS;
    }
    
    public boolean isCompleted() {
        return status == RequestStatus.APPROVED || status == RequestStatus.REJECTED || status == RequestStatus.CANCELLED;
    }
}

