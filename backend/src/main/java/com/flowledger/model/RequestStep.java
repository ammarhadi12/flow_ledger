package com.flowledger.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "request_steps")
public class RequestStep {
    
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "request_step_id", length = 36)
    private String requestStepId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id", nullable = false)
    private Request request;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_id", nullable = false)
    private WorkflowStep step;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to")
    private User assignedTo;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "decision", columnDefinition = "ENUM('PENDING', 'APPROVED', 'REJECTED')")
    private Decision decision = Decision.PENDING;
    
    @Column(name = "decision_date")
    private LocalDateTime decisionDate;
    
    @Column(name = "remarks")
    private String remarks;
    
    // Constructors
    public RequestStep() {}
    
    public RequestStep(Request request, WorkflowStep step, User assignedTo) {
        this.request = request;
        this.step = step;
        this.assignedTo = assignedTo;
    }
    
    // Getters and Setters
    public String getRequestStepId() {
        return requestStepId;
    }
    
    public void setRequestStepId(String requestStepId) {
        this.requestStepId = requestStepId;
    }
    
    public Request getRequest() {
        return request;
    }
    
    public void setRequest(Request request) {
        this.request = request;
    }
    
    public WorkflowStep getStep() {
        return step;
    }
    
    public void setStep(WorkflowStep step) {
        this.step = step;
    }
    
    public User getAssignedTo() {
        return assignedTo;
    }
    
    public void setAssignedTo(User assignedTo) {
        this.assignedTo = assignedTo;
    }
    
    public Decision getDecision() {
        return decision;
    }
    
    public void setDecision(Decision decision) {
        this.decision = decision;
        if (decision != Decision.PENDING && decisionDate == null) {
            decisionDate = LocalDateTime.now();
        }
    }
    
    public LocalDateTime getDecisionDate() {
        return decisionDate;
    }
    
    public void setDecisionDate(LocalDateTime decisionDate) {
        this.decisionDate = decisionDate;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    
    public enum Decision {
        PENDING, APPROVED, REJECTED
    }
    
    // Helper methods
    public String getStepName() {
        return step != null ? step.getStepName() : null;
    }
    
    public Integer getStepOrder() {
        return step != null ? step.getStepOrder() : null;
    }
    
    public String getAssignedToName() {
        return assignedTo != null ? assignedTo.getFullName() : null;
    }
    
    public boolean isPending() {
        return decision == Decision.PENDING;
    }
    
    public boolean isCompleted() {
        return decision == Decision.APPROVED || decision == Decision.REJECTED;
    }
    
    public void approve(String remarks) {
        this.decision = Decision.APPROVED;
        this.remarks = remarks;
        this.decisionDate = LocalDateTime.now();
    }
    
    public void reject(String remarks) {
        this.decision = Decision.REJECTED;
        this.remarks = remarks;
        this.decisionDate = LocalDateTime.now();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RequestStep that = (RequestStep) o;
        return Objects.equals(requestStepId, that.requestStepId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(requestStepId);
    }
}

