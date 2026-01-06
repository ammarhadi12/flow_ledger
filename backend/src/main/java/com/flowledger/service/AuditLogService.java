package com.flowledger.service;

import com.flowledger.model.AuditLog;
import com.flowledger.model.User;
import com.flowledger.repository.AuditLogRepository;
import com.flowledger.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AuditLogService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private UserRepository userRepository;

    public void logAction(String entityName, String entityId, String action, Long performedByUserId) {
        try {
            User performedBy = userRepository.findById(String.valueOf(performedByUserId))
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + performedByUserId));

            AuditLog auditLog = new AuditLog(entityName, entityId, action, performedBy);
            auditLogRepository.save(auditLog);
        } catch (Exception e) {
            // Log the error but don't throw exception to avoid breaking the main operation
            System.err.println("Failed to log audit action: " + e.getMessage());
        }
    }

    @Transactional(readOnly = true)
    public List<AuditLog> getAllAuditLogs() {
        return auditLogRepository.findAllOrderByPerformedAtDesc();
    }

    @Transactional(readOnly = true)
    public List<AuditLog> getAuditLogsByUser(Long userId) {
        return auditLogRepository.findByPerformedByUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<AuditLog> getAuditLogsByEntity(String entityName, String entityId) {
        return auditLogRepository.findByEntityNameAndEntityId(entityName, entityId);
    }

    @Transactional(readOnly = true)
    public List<AuditLog> getAuditLogsByAction(String action) {
        return auditLogRepository.findByAction(action);
    }
}