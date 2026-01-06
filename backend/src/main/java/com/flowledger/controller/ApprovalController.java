package com.flowledger.controller;

import com.flowledger.dto.ApprovalRequest;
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
    
    @PostMapping("/approve")
    public ResponseEntity<ApprovalResponse> approveTask(@RequestBody ApprovalRequest request) {
        try {
            String currentUserId = getCurrentUserId();
            if (currentUserId == null) {
                return ResponseEntity.status(401).build();
            }
            ApprovalResponse approval = approvalService.approveTask(request.getTaskId(), request.getComments(), currentUserId);
            return ResponseEntity.ok(approval);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApprovalResponse("Error: " + e.getMessage()));
        }
    }
    
    @PostMapping("/reject")
    public ResponseEntity<ApprovalResponse> rejectTask(@RequestBody ApprovalRequest request) {
        try {
            String currentUserId = getCurrentUserId();
            if (currentUserId == null) {
                return ResponseEntity.status(401).build();
            }
            
            ApprovalResponse approval = approvalService.rejectTask(request.getTaskId(), request.getComments(), currentUserId);
            return ResponseEntity.ok(approval);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApprovalResponse("Error: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{approvalId}")
    public ResponseEntity<ApprovalResponse> getApprovalById(@PathVariable String approvalId) {
        try {
            if (!isAdminOrManager()) {
                 return ResponseEntity.status(403).build();
            }
            
            ApprovalResponse approval = approvalService.getApprovalById(approvalId);
            return ResponseEntity.ok(approval);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<ApprovalResponse>> getApprovalsByTask(@PathVariable String taskId) {
        try {
            // Can add more checks here if needed, keeping it open for now or similar to task logic
            List<ApprovalResponse> approvals = approvalService.getApprovalsByTask(taskId);
            return ResponseEntity.ok(approvals);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ApprovalResponse>> getApprovalsByUser(@PathVariable String userId) {
        try {
            String currentUserId = getCurrentUserId();
            if (currentUserId == null) {
                return ResponseEntity.status(401).build();
            }
            
            if (!isAdminOrManager() && !userId.equals(currentUserId)) {
                return ResponseEntity.status(403).build();
            }
            
            List<ApprovalResponse> approvals = approvalService.getApprovalsByUser(userId);
            return ResponseEntity.ok(approvals);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ApprovalResponse>> getApprovalsByStatus(@PathVariable String status) {
        try {
            if (!isAdminOrManager()) {
                return ResponseEntity.status(403).build();
            }
            
            Approval.ApprovalStatus approvalStatus = Approval.ApprovalStatus.valueOf(status.toUpperCase());
            List<ApprovalResponse> approvals = approvalService.getApprovalsByStatus(approvalStatus);
            return ResponseEntity.ok(approvals);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    private String getCurrentUserId() {
        try {
            org.springframework.security.core.Authentication authentication = 
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
            
            if (authentication != null && authentication.getPrincipal() instanceof com.flowledger.security.UserPrincipal) {
                return ((com.flowledger.security.UserPrincipal) authentication.getPrincipal()).getUserId();
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }
    
    private boolean isAdminOrManager() {
        try {
            org.springframework.security.core.Authentication authentication = 
                org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
            
            if (authentication == null) return false;
            
            return authentication.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN") || a.getAuthority().equals("ROLE_MANAGER"));
        } catch (Exception e) {
            return false;
        }
    }
}
