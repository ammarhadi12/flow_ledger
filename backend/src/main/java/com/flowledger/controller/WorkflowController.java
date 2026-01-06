package com.flowledger.controller;

import com.flowledger.dto.WorkflowRequest;
import com.flowledger.dto.WorkflowResponse;
import com.flowledger.service.WorkflowService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workflows")
@CrossOrigin(origins = "*", maxAge = 3600)
public class WorkflowController {
    
    @Autowired
    private WorkflowService workflowService;
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<List<WorkflowResponse>> getAllWorkflows() {
        try {
            List<WorkflowResponse> workflows = workflowService.getAllWorkflows();
            return ResponseEntity.ok(workflows);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/{workflowId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<WorkflowResponse> getWorkflowById(@PathVariable String workflowId) {
        try {
            WorkflowResponse workflow = workflowService.getWorkflowById(workflowId);
            return ResponseEntity.ok(workflow);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/creator/{userId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER') or #userId == authentication.principal.userId")
    public ResponseEntity<List<WorkflowResponse>> getWorkflowsByCreator(@PathVariable String userId) {
        try {
            List<WorkflowResponse> workflows = workflowService.getWorkflowsByCreator(userId);
            return ResponseEntity.ok(workflows);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<List<WorkflowResponse>> searchWorkflows(@RequestParam String searchTerm) {
        try {
            List<WorkflowResponse> workflows = workflowService.searchWorkflows(searchTerm);
            return ResponseEntity.ok(workflows);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<WorkflowResponse> createWorkflow(@Valid @RequestBody WorkflowRequest workflowRequest) {
        try {
            // Get current user ID for audit logging
            Long currentUserId = getCurrentUserId();
            WorkflowResponse workflow = workflowService.createWorkflow(workflowRequest, currentUserId);
            return ResponseEntity.ok(workflow);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new WorkflowResponse("Error: " + e.getMessage()));
        }
    }
    
    @DeleteMapping("/{workflowId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<String> deleteWorkflow(@PathVariable String workflowId) {
        try {
            // Get current user ID for audit logging
            Long currentUserId = getCurrentUserId();
            workflowService.deleteWorkflow(workflowId, currentUserId != null ? currentUserId.toString() : null);
            return ResponseEntity.ok("Workflow deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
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
