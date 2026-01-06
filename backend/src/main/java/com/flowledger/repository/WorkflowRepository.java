package com.flowledger.repository;

import com.flowledger.model.Workflow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WorkflowRepository extends JpaRepository<Workflow, String> {
    
    @Query("SELECT w FROM Workflow w JOIN FETCH w.createdBy WHERE w.workflowId = ?1")
    Optional<Workflow> findByWorkflowIdWithCreator(String workflowId);
    
    @Query("SELECT w FROM Workflow w JOIN FETCH w.createdBy WHERE w.createdBy.userId = ?1 ORDER BY w.createdAt DESC")
    List<Workflow> findByCreatedBy(String userId);
    
    @Query("SELECT w FROM Workflow w JOIN FETCH w.createdBy WHERE w.workflowName LIKE %?1% OR w.description LIKE %?1%")
    List<Workflow> findByWorkflowNameContainingOrDescriptionContaining(String name, String description);
    
    @Query("SELECT w FROM Workflow w JOIN FETCH w.createdBy LEFT JOIN FETCH w.tasks WHERE w.workflowId = ?1")
    Optional<Workflow> findByWorkflowIdWithTasks(String workflowId);
}
