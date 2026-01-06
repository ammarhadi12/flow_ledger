package com.flowledger.repository;

import com.flowledger.model.WorkflowTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WorkflowTaskRepository extends JpaRepository<WorkflowTask, String> {

    @Query("SELECT t FROM WorkflowTask t JOIN FETCH t.workflow JOIN FETCH t.assignedTo WHERE t.taskId = ?1")
    Optional<WorkflowTask> findByTaskIdWithDetails(String taskId);
    
    @Query("SELECT t FROM WorkflowTask t JOIN FETCH t.workflow WHERE t.workflow.workflowId = ?1 ORDER BY t.stepOrder")
    List<WorkflowTask> findByWorkflowIdOrderByStepOrder(String workflowId);
    
    @Query("SELECT t FROM WorkflowTask t JOIN FETCH t.assignedTo WHERE t.assignedTo.userId = ?1 ORDER BY t.updatedAt DESC")
    List<WorkflowTask> findByAssignedToUserId(String userId);
    
    @Query("SELECT t FROM WorkflowTask t JOIN FETCH t.workflow JOIN FETCH t.assignedTo WHERE t.assignedTo.userId = ?1")
    List<WorkflowTask> findByAssignedToWithDetails(String userId);
    
    @Query("SELECT t FROM WorkflowTask t WHERE t.status = ?1 ORDER BY t.createdAt DESC")
    List<WorkflowTask> findByStatus(WorkflowTask.TaskStatus status);
}
