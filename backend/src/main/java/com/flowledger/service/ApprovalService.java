package com.flowledger.service;

import com.flowledger.dto.ApprovalResponse;
import com.flowledger.model.Approval;
import com.flowledger.model.WorkflowTask;
import com.flowledger.model.User;
import com.flowledger.repository.ApprovalRepository;
import com.flowledger.repository.WorkflowTaskRepository;
import com.flowledger.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ApprovalService {
    
    @Autowired
    private ApprovalRepository approvalRepository;
    
    @Autowired
    private WorkflowTaskRepository taskRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private AuditLogService auditLogService;
    
    public ApprovalResponse approveTask(Long taskId, String comments, Long approvedByUserId) {
        // Get the task
        WorkflowTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));
        
        // Get the approver
        User approver = userRepository.findById(String.valueOf(approvedByUserId))
                .orElseThrow(() -> new RuntimeException("Approver not found with id: " + approvedByUserId));
        
        // Create approval record
        Approval approval = new Approval(task, approver, Approval.ApprovalStatus.APPROVED, comments);
        Approval savedApproval = approvalRepository.save(approval);
        
        // Update task status
        task.setStatus(WorkflowTask.TaskStatus.COMPLETED);
        taskRepository.save(task);
        
        // Audit log
        if (approvedByUserId != null) {
            auditLogService.logAction("APPROVAL", String.valueOf(savedApproval.getApprovalId()), "APPROVE", approvedByUserId);
        }
        
        return convertToApprovalResponse(savedApproval);
    }
    
    public ApprovalResponse rejectTask(Long taskId, String comments, Long rejectedByUserId) {
        // Get the task
        WorkflowTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));
        
        // Get the approver
        User approver = userRepository.findById(String.valueOf(rejectedByUserId))
                .orElseThrow(() -> new RuntimeException("Approver not found with id: " + rejectedByUserId));
        
        // Create approval record
        Approval approval = new Approval(task, approver, Approval.ApprovalStatus.REJECTED, comments);
        Approval savedApproval = approvalRepository.save(approval);
        
        // Update task status
        task.setStatus(WorkflowTask.TaskStatus.REJECTED);
        taskRepository.save(task);
        
        // Audit log
        if (rejectedByUserId != null) {
            auditLogService.logAction("APPROVAL", String.valueOf(savedApproval.getApprovalId()), "REJECT", rejectedByUserId);
        }
        
        return convertToApprovalResponse(savedApproval);
    }
    
    @Transactional(readOnly = true)
    public List<ApprovalResponse> getApprovalsByTask(Long taskId) {
        return approvalRepository.findByTaskId(taskId).stream()
                .map(this::convertToApprovalResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<ApprovalResponse> getApprovalsByUser(String userId) {
        return approvalRepository.findByApprovedBy(userId).stream()
                .map(this::convertToApprovalResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<ApprovalResponse> getApprovalsByStatus(Approval.ApprovalStatus status) {
        return approvalRepository.findByApprovalStatus(status).stream()
                .map(this::convertToApprovalResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public ApprovalResponse getApprovalById(Long approvalId) {
        Approval approval = approvalRepository.findById(approvalId)
                .orElseThrow(() -> new RuntimeException("Approval not found with id: " + approvalId));
        return convertToApprovalResponse(approval);
    }
    
    private ApprovalResponse convertToApprovalResponse(Approval approval) {
        return new ApprovalResponse(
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
