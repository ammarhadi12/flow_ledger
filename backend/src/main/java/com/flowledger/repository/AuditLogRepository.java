package com.flowledger.repository;

import com.flowledger.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, String> {
    
    @Query("SELECT a FROM AuditLog a JOIN FETCH a.performedBy WHERE a.performedBy.userId = ?1 ORDER BY a.performedAt DESC")
    List<AuditLog> findByPerformedByUserId(String userId);
    
    @Query("SELECT a FROM AuditLog a WHERE a.entityType = ?1 AND a.entityId = ?2 ORDER BY a.performedAt DESC")
    List<AuditLog> findByEntityNameAndEntityId(String entityName, String entityId);
    
    @Query("SELECT a FROM AuditLog a WHERE a.action = ?1 ORDER BY a.performedAt DESC")
    List<AuditLog> findByAction(String action);
    
    @Query("SELECT a FROM AuditLog a ORDER BY a.performedAt DESC")
    List<AuditLog> findAllOrderByPerformedAtDesc();
}
