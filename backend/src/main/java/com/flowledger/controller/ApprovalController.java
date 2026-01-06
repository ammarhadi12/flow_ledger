package com.flowledger.controller;

import com.flowledger.dto.ApprovalResponse;
import com.flowledger.model.Approval;
import com.flowledger.service.ApprovalService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/approvals")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ApprovalController {
    
    @Autowired
    private ApprovalService approvalService;
    
    @PostMapping("/{taskId}/approve")
    public ResponseEntity<ApprovalResponse> approveTask(
            @PathVariable Long taskId,
            @RequestParam @NotBlank String comments) {
        try {
            Long currentUserId = getCurrentUserId();
            if (currentUserId == null) {
                return ResponseEntity.badRequest().build();
            }
            ApprovalResponse approval = approvalService.approveTask(taskId, comments, currentUserId);
            return ResponseEntity.ok(approval);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApprovalResponse("Error: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{taskId}/reject")
    public ResponseEntity<ApprovalResponse> rejectTask(
            @PathVariable Long taskId,
            @RequestParam @NotBlank String comments) {
        try {
            Long currentUserId = getCurrentUserId();
            if (currentUserId == null) {
                return ResponseEntity.badRequest().build();
            }
            
            ApprovalResponse approval = approvalService.rejectTask(taskId, comments, currentUserId);
            return ResponseEntity.ok(approval);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApprovalResponse("Error: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{approvalId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ApprovalResponse> getApprovalById(@PathVariable Long approvalId) {
        try {
            ApprovalResponse approval = approvalService.getApprovalById(approvalId);
            return ResponseEntity.ok(approval);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<ApprovalResponse>> getApprovalsByTask(@PathVariable Long taskId) {
        try {
            List<ApprovalResponse> approvals = approvalService.getApprovalsByTask(taskId);
            return ResponseEntity.ok(approvals);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER') or #userId == authentication.principal.userId")
    public ResponseEntity<List<ApprovalResponse>> getApprovalsByUser(@PathVariable String userId) {
        try {
            List<ApprovalResponse> approvals = approvalService.getApprovalsByUser(userId);
            return ResponseEntity.ok(approvals);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<List<ApprovalResponse>> getApprovalsByStatus(@PathVariable String status) {
        try {
            Approval.ApprovalStatus approvalStatus = Approval.ApprovalStatus.valueOf(status.toUpperCase());
            List<ApprovalResponse> approvals = approvalService.getApprovalsByStatus(approvalStatus);
            return ResponseEntity.ok(approvals);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    private Long getCurrentUserId() {
        try {
            // This would normally be extracted from the authentication token
            // For now, we'll return null which means no audit logging for the operation
            return null;
        } catch (Exception e) {
            return null;
        }
    }
}
