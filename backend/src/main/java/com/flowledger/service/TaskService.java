package com.flowledger.service;

import com.flowledger.dto.TaskRequest;
import com.flowledger.dto.TaskResponse;
import com.flowledger.model.User;
import com.flowledger.model.Workflow;
import com.flowledger.model.WorkflowTask;
import com.flowledger.model.Approval;
import com.flowledger.repository.WorkflowTaskRepository;
import com.flowledger.repository.WorkflowRepository;
import com.flowledger.repository.UserRepository;
import com.flowledger.repository.ApprovalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TaskService {
    
    @Autowired
    private WorkflowTaskRepository taskRepository;
    
    @Autowired
    private WorkflowRepository workflowRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ApprovalRepository approvalRepository;
    
    @Autowired
    private AuditLogService auditLogService;
    
    public TaskResponse createTask(TaskRequest taskRequest, String performedByUserId) {
        // Get the workflow
        Workflow workflow = workflowRepository.findById(taskRequest.getWorkflowId())
                .orElseThrow(() -> new RuntimeException("Workflow not found with id: " + taskRequest.getWorkflowId()));
        
        // Get assigned user if provided
        User assignedUser = null;
        if (taskRequest.getAssignedTo() != null) {
            assignedUser = userRepository.findById(taskRequest.getAssignedTo())
                    .orElseThrow(() -> new RuntimeException("Assigned user not found with id: " + taskRequest.getAssignedTo()));
        }
        
        // Create task
        WorkflowTask task = new WorkflowTask(workflow, taskRequest.getTaskName(), assignedUser, taskRequest.getStepOrder());
        WorkflowTask savedTask = taskRepository.save(task);
        
        // Audit log
        if (performedByUserId != null) {
            auditLogService.logAction("TASK", String.valueOf(savedTask.getTaskId()), "CREATE", Long.parseLong(performedByUserId));
        }
        
        return convertToTaskResponse(savedTask);
    }
    
    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long taskId) {
        WorkflowTask task = taskRepository.findByTaskIdWithDetails(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));
        return convertToTaskResponse(task);
    }
    
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByWorkflow(String workflowId) {
        return taskRepository.findByWorkflowIdOrderByStepOrder(workflowId).stream()
                .map(this::convertToTaskResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByAssignedUser(String userId) {
        return taskRepository.findByAssignedToWithDetails(userId).stream()
                .map(this::convertToTaskResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByStatus(WorkflowTask.TaskStatus status) {
        return taskRepository.findByStatus(status).stream()
                .map(this::convertToTaskResponse)
                .collect(Collectors.toList());
    }
    
    public TaskResponse updateTaskStatus(Long taskId, WorkflowTask.TaskStatus status, String performedByUserId) {
        WorkflowTask task = taskRepository.findByTaskIdWithDetails(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));
        
        task.setStatus(status);
        WorkflowTask savedTask = taskRepository.save(task);
        
        // Audit log
        if (performedByUserId != null) {
            auditLogService.logAction("TASK", String.valueOf(taskId), "UPDATE_STATUS", Long.parseLong(performedByUserId));
        }
        
        return convertToTaskResponse(savedTask);
    }
    
    public void deleteTask(Long taskId, String performedByUserId) {
        WorkflowTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));
        
        taskRepository.delete(task);
        
        // Audit log
        if (performedByUserId != null) {
            auditLogService.logAction("TASK", String.valueOf(taskId), "DELETE", Long.parseLong(performedByUserId));
        }
    }
    
    private TaskResponse convertToTaskResponse(WorkflowTask task) {
        TaskResponse response = new TaskResponse(
                task.getTaskId(),
                String.valueOf(task.getWorkflow().getWorkflowId()),
                task.getTaskName(),
                task.getAssignedTo() != null ? String.valueOf(task.getAssignedTo().getUserId()) : null,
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
    
    private com.flowledger.dto.ApprovalResponse convertToApprovalResponse(Approval approval) {
        return new com.flowledger.dto.ApprovalResponse(
                approval.getApprovalId(),
                approval.getTask().getTaskId(),
                approval.getTask().getTaskName(),
                approval.getApprovedBy().getUserId(),
                approval.getApprovedBy().getUsername(),
                approval.getApprovalStatus().name(),
                approval.getComments(),
                approval.getApprovedAt()
        );
    }
}
