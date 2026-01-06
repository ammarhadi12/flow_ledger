package com.flowledger.controller;

import com.flowledger.dto.TaskRequest;
import com.flowledger.dto.TaskResponse;
import com.flowledger.model.WorkflowTask;
import com.flowledger.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*", maxAge = 3600)
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable String taskId) {
        try {
            TaskResponse task = taskService.getTaskById(taskId);
            
            // Security check
            String currentUserId = getCurrentUserId();
            if (currentUserId == null) {
                return ResponseEntity.status(401).build();
            }
            
            boolean isAssignedUser = task.getAssignedTo() != null && task.getAssignedTo().equals(currentUserId);
            if (!isAdminOrManager() && !isAssignedUser) {
                return ResponseEntity.status(403).build();
            }
            
            return ResponseEntity.ok(task);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/workflow/{workflowId}")
    public ResponseEntity<List<TaskResponse>> getTasksByWorkflow(@PathVariable String workflowId) {
        try {
            if (!isAdminOrManager()) {
                return ResponseEntity.status(403).build();
            }
            
            List<TaskResponse> tasks = taskService.getTasksByWorkflow(workflowId);
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TaskResponse>> getTasksByAssignedUser(@PathVariable String userId) {
        try {
            String currentUserId = getCurrentUserId();
            if (currentUserId == null) {
                return ResponseEntity.status(401).build();
            }
            
            if (!isAdminOrManager() && !userId.equals(currentUserId)) {
                return ResponseEntity.status(403).build();
            }
            
            List<TaskResponse> tasks = taskService.getTasksByAssignedUser(userId);
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build(); // 400
        }
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskResponse>> getTasksByStatus(@PathVariable String status) {
        try {
            if (!isAdminOrManager()) {
                return ResponseEntity.status(403).build();
            }
            
            WorkflowTask.TaskStatus taskStatus = WorkflowTask.TaskStatus.valueOf(status.toUpperCase());
            List<TaskResponse> tasks = taskService.getTasksByStatus(taskStatus);
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/my-tasks")
    public ResponseEntity<List<TaskResponse>> getMyTasks() {
        try {
            String currentUserId = getCurrentUserId();
            if (currentUserId == null) {
                return ResponseEntity.status(401).build(); // Unauthorized if no user found
            }
            List<TaskResponse> tasks = taskService.getTasksByAssignedUser(currentUserId);
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest taskRequest) {
        try {
            if (!isAdminOrManager()) {
                return ResponseEntity.status(403).build();
            }
            
            // Get current user ID for audit logging
            String currentUserId = getCurrentUserId();
            TaskResponse task = taskService.createTask(taskRequest, currentUserId);
            return ResponseEntity.ok(task);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new TaskResponse("Error: " + e.getMessage()));
        }
    }
    
    @PutMapping("/{taskId}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(@PathVariable String taskId, @RequestParam String status) {
        try {
            // Anyone can update status if they have access to the task? 
            // Usually only assigned user or admin/manager. 
            // For now, let's keep it open or check assignment.
            // Matching logic with getTaskById for consistency
            
            String currentUserId = getCurrentUserId();
            if (currentUserId == null) {
                 return ResponseEntity.status(401).build();
            }

            TaskResponse existingTask = taskService.getTaskById(taskId);
            boolean isAssignedUser = existingTask.getAssignedTo() != null && existingTask.getAssignedTo().equals(currentUserId);
            
            if (!isAdminOrManager() && !isAssignedUser) {
                return ResponseEntity.status(403).build();
            }

            WorkflowTask.TaskStatus taskStatus = WorkflowTask.TaskStatus.valueOf(status.toUpperCase());
            TaskResponse task = taskService.updateTaskStatus(taskId, taskStatus, currentUserId);
            return ResponseEntity.ok(task);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new TaskResponse("Error: " + e.getMessage()));
        }
    }
    
    @DeleteMapping("/{taskId}")
    public ResponseEntity<String> deleteTask(@PathVariable String taskId) {
        try {
            if (!isAdminOrManager()) {
                 return ResponseEntity.status(403).build();
            }
            
            String currentUserId = getCurrentUserId();
            taskService.deleteTask(taskId, currentUserId);
            return ResponseEntity.ok("Task deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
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
