package com.flowledger.model;

import org.hibernate.annotations.GenericGenerator;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "approvals")
public class Approval {
    
    public enum ApprovalStatus {
        APPROVED, REJECTED
    }
    
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "approval_id", length = 36)
    private String approvalId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private WorkflowTask task;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by", nullable = false)
    private User approvedBy;
    
    @NotNull(message = "Approval status is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "approval_status", nullable = false, columnDefinition = "ENUM('Approved', 'Rejected')")
    private ApprovalStatus approvalStatus;
    
    @Size(max = 1000, message = "Comments cannot exceed 1000 characters")
    @Column(name = "comments", columnDefinition = "TEXT")
    private String comments;
    
    @Column(name = "approved_at", nullable = false)
    private LocalDateTime approvedAt;
    
    public Approval() {
        this.approvedAt = LocalDateTime.now();
    }
    
    public Approval(WorkflowTask task, User approvedBy, ApprovalStatus approvalStatus, String comments) {
        this.task = task;
        this.approvedBy = approvedBy;
        this.approvalStatus = approvalStatus;
        this.comments = comments;
        this.approvedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
        public String getApprovalId() {
            return approvalId;
        }
    
        public void setApprovalId(String approvalId) {
            this.approvalId = approvalId;
        }    
    public WorkflowTask getTask() {
        return task;
    }
    
    public void setTask(WorkflowTask task) {
        this.task = task;
    }
    
    public User getApprovedBy() {
        return approvedBy;
    }
    
    public void setApprovedBy(User approvedBy) {
        this.approvedBy = approvedBy;
    }
    
    public ApprovalStatus getApprovalStatus() {
        return approvalStatus;
    }
    
    public void setApprovalStatus(ApprovalStatus approvalStatus) {
        this.approvalStatus = approvalStatus;
    }
    
    public String getComments() {
        return comments;
    }
    
    public void setComments(String comments) {
        this.comments = comments;
    }
    
    public LocalDateTime getApprovedAt() {
        return approvedAt;
    }
    
    public void setApprovedAt(LocalDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }
}
