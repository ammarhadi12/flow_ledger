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
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER') or #taskId == authentication.principal.userId")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long taskId) {
        try {
            TaskResponse task = taskService.getTaskById(taskId);
            return ResponseEntity.ok(task);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/workflow/{workflowId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<List<TaskResponse>> getTasksByWorkflow(@PathVariable String workflowId) {
        try {
            List<TaskResponse> tasks = taskService.getTasksByWorkflow(workflowId);
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/assigned/{userId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER') or #userId == authentication.principal.userId")
    public ResponseEntity<List<TaskResponse>> getTasksByAssignedUser(@PathVariable String userId) {
        try {
            List<TaskResponse> tasks = taskService.getTasksByAssignedUser(userId);
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<List<TaskResponse>> getTasksByStatus(@PathVariable String status) {
        try {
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
                return ResponseEntity.badRequest().build();
            }
            List<TaskResponse> tasks = taskService.getTasksByAssignedUser(currentUserId);
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest taskRequest) {
        try {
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
    public ResponseEntity<TaskResponse> updateTaskStatus(@PathVariable Long taskId, @RequestParam String status) {
        try {
            WorkflowTask.TaskStatus taskStatus = WorkflowTask.TaskStatus.valueOf(status.toUpperCase());
            String currentUserId = getCurrentUserId();
            TaskResponse task = taskService.updateTaskStatus(taskId, taskStatus, currentUserId);
            return ResponseEntity.ok(task);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new TaskResponse("Error: " + e.getMessage()));
        }
    }
    
    @DeleteMapping("/{taskId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<String> deleteTask(@PathVariable Long taskId) {
        try {
            String currentUserId = getCurrentUserId();
            taskService.deleteTask(taskId, currentUserId);
            return ResponseEntity.ok("Task deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
    
    private String getCurrentUserId() {
        try {
            // This would normally be extracted from the authentication token
            // For now, we'll return null which means no audit logging for the operation
            return null;
        } catch (Exception e) {
            return null;
        }
    }
}
