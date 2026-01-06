package com.flowledger.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.GenericGenerator;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "workflow_steps")
public class WorkflowStep {
    
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "step_id", length = 36)
    private String stepId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workflow_id", nullable = false)
    private Workflow workflow;
    
    @NotNull
    @Column(name = "step_order", nullable = false)
    private Integer stepOrder;
    
    @NotBlank
    @Size(max = 100)
    @Column(name = "step_name", nullable = false)
    private String stepName;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approver_role_id")
    private Role approverRole;
    
    @Column(name = "is_mandatory", columnDefinition = "TINYINT(1)")
    private Boolean isMandatory = true;
    
    @OneToMany(mappedBy = "step", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<RequestStep> requestSteps = new HashSet<>();
    
    // Constructors
    public WorkflowStep() {}
    
    public WorkflowStep(Workflow workflow, Integer stepOrder, String stepName, Role approverRole) {
        this.workflow = workflow;
        this.stepOrder = stepOrder;
        this.stepName = stepName;
        this.approverRole = approverRole;
    }
    
    // Getters and Setters
    public String getStepId() {
        return stepId;
    }
    
    public void setStepId(String stepId) {
        this.stepId = stepId;
    }
    
    public Workflow getWorkflow() {
        return workflow;
    }
    
    public void setWorkflow(Workflow workflow) {
        this.workflow = workflow;
    }
    
    public Integer getStepOrder() {
        return stepOrder;
    }
    
    public void setStepOrder(Integer stepOrder) {
        this.stepOrder = stepOrder;
    }
    
    public String getStepName() {
        return stepName;
    }
    
    public void setStepName(String stepName) {
        this.stepName = stepName;
    }
    
    public Role getApproverRole() {
        return approverRole;
    }
    
    public void setApproverRole(Role approverRole) {
        this.approverRole = approverRole;
    }
    
    public Boolean getIsMandatory() {
        return isMandatory;
    }
    
    public void setIsMandatory(Boolean isMandatory) {
        this.isMandatory = isMandatory;
    }
    
    public Set<RequestStep> getRequestSteps() {
        return requestSteps;
    }
    
    public void setRequestSteps(Set<RequestStep> requestSteps) {
        this.requestSteps = requestSteps;
    }
    
    // Helper methods
    public String getApproverRoleName() {
        return approverRole != null ? approverRole.getRoleName() : null;
    }
    
    public boolean hasApproverRole() {
        return approverRole != null;
    }
}

