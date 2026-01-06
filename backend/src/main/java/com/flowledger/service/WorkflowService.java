package com.flowledger.service;

import com.flowledger.dto.WorkflowRequest;
import com.flowledger.dto.WorkflowResponse;
import com.flowledger.dto.TaskRequest;
import com.flowledger.model.User;
import com.flowledger.model.Workflow;
import com.flowledger.model.WorkflowTask;
import com.flowledger.repository.WorkflowRepository;
import com.flowledger.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class WorkflowService {
    
    @Autowired
    private WorkflowRepository workflowRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private AuditLogService auditLogService;
    
    public WorkflowResponse createWorkflow(WorkflowRequest workflowRequest, Long performedByUserId) {
        // Get the creator
        User creator = userRepository.findById(workflowRequest.getCreatedBy())
                .orElseThrow(() -> new RuntimeException("Creator not found with id: " + workflowRequest.getCreatedBy()));
        
        // Create workflow
        Workflow workflow = new Workflow(
                workflowRequest.getWorkflowName(),
                workflowRequest.getDescription(),
                creator
        );
        
        Workflow savedWorkflow = workflowRepository.save(workflow);
        
        // Create tasks if provided
        if (workflowRequest.getTasks() != null && !workflowRequest.getTasks().isEmpty()) {
            for (TaskRequest taskRequest : workflowRequest.getTasks()) {
                User assignedUser = null;
                if (taskRequest.getAssignedTo() != null) {
                    assignedUser = userRepository.findById(taskRequest.getAssignedTo())
                            .orElseThrow(() -> new RuntimeException("Assigned user not found with id: " + taskRequest.getAssignedTo()));
                }
                
                WorkflowTask task = new WorkflowTask(savedWorkflow, taskRequest.getTaskName(), assignedUser, taskRequest.getStepOrder());
                savedWorkflow.getTasks().add(task);
            }
            workflowRepository.save(savedWorkflow);
        }
        
        // Audit log
        if (performedByUserId != null) {
            auditLogService.logAction("WORKFLOW", String.valueOf(savedWorkflow.getWorkflowId()), "CREATE", performedByUserId.toString());
        }
        
        return convertToWorkflowResponse(savedWorkflow);
    }
    
    @Transactional(readOnly = true)
    public WorkflowResponse getWorkflowById(String workflowId) {
        Workflow workflow = workflowRepository.findByWorkflowIdWithTasks(workflowId)
                .orElseThrow(() -> new RuntimeException("Workflow not found with id: " + workflowId));
        return convertToWorkflowResponse(workflow);
    }
    
    @Transactional(readOnly = true)
    public List<WorkflowResponse> getAllWorkflows() {
        return workflowRepository.findAll().stream()
                .map(this::convertToWorkflowResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<WorkflowResponse> getWorkflowsByCreator(String userId) {
        return workflowRepository.findByCreatedBy(userId).stream()
                .map(this::convertToWorkflowResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<WorkflowResponse> searchWorkflows(String searchTerm) {
        return workflowRepository.findByWorkflowNameContainingOrDescriptionContaining(searchTerm, searchTerm).stream()
                .map(this::convertToWorkflowResponse)
                .collect(Collectors.toList());
    }
    
    public void deleteWorkflow(String workflowId, String performedByUserId) {
        Workflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new RuntimeException("Workflow not found with id: " + workflowId));
        
        workflowRepository.delete(workflow);
        
        // Audit log
        if (performedByUserId != null) {
            auditLogService.logAction("WORKFLOW", workflowId, "DELETE", performedByUserId);
        }
    }
    
    private WorkflowResponse convertToWorkflowResponse(Workflow workflow) {
        WorkflowResponse response = new WorkflowResponse(
                workflow.getWorkflowId(),
                workflow.getWorkflowName(),
                workflow.getDescription(),
                String.valueOf(workflow.getCreatedBy().getUserId()),
                workflow.getCreatedBy().getUsername(),
                workflow.getCreatedAt()
        );
        
        // Convert tasks
        if (workflow.getTasks() != null) {
            response.setTasks(workflow.getTasks().stream()
                    .map(this::convertToTaskResponse)
                    .collect(Collectors.toList()));
        }
        
        return response;
    }
    
    private com.flowledger.dto.TaskResponse convertToTaskResponse(WorkflowTask task) {
        com.flowledger.dto.TaskResponse response = new com.flowledger.dto.TaskResponse(
                task.getTaskId(),
                String.valueOf(task.getWorkflow().getWorkflowId()),
                task.getTaskName(),
                task.getAssignedTo() != null ? task.getAssignedTo().getUserId().toString() : null,
                task.getAssignedTo() != null ? task.getAssignedTo().getUsername() : null,
                task.getStepOrder(),
                task.getStatus().name(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
        
        // Convert approvals
        if (task.getApprovals() != null) {
            response.setApprovals(task.getApprovals().stream()
                    .map(this::convertToApprovalResponse)
                    .collect(Collectors.toList()));
        }
        
        return response;
    }
    
    private com.flowledger.dto.ApprovalResponse convertToApprovalResponse(com.flowledger.model.Approval approval) {
        return new com.flowledger.dto.ApprovalResponse(
                approval.getApprovalId(),
                approval.getTask().getTaskId(),
                approval.getTask().getTaskName(),
                approval.getApprovedBy().getUserId().toString(),
                approval.getApprovedBy().getUsername(),
                approval.getApprovalStatus().name(),
                approval.getComments(),
                approval.getApprovedAt()
        );
    }
}
