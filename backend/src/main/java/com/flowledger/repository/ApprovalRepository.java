package com.flowledger.repository;

import com.flowledger.model.Approval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApprovalRepository extends JpaRepository<Approval, String> {

    @Query("SELECT a FROM Approval a JOIN FETCH a.task JOIN FETCH a.approvedBy WHERE a.approvalId = ?1")
    Optional<Approval> findByApprovalIdWithDetails(String approvalId);

    @Query("SELECT a FROM Approval a JOIN FETCH a.task JOIN FETCH a.approvedBy WHERE a.task.taskId = ?1")
    List<Approval> findByTaskId(String taskId);

    @Query("SELECT a FROM Approval a JOIN FETCH a.approvedBy WHERE a.approvedBy.userId = ?1 ORDER BY a.approvedAt DESC")
    List<Approval> findByApprovedBy(String userId);

    @Query("SELECT a FROM Approval a WHERE a.approvalStatus = ?1 ORDER BY a.approvedAt DESC")
    List<Approval> findByApprovalStatus(Approval.ApprovalStatus status);

    @Query("SELECT a FROM Approval a JOIN FETCH a.task WHERE a.task.taskId = ?1 ORDER BY a.approvedAt DESC")
    List<Approval> findByTaskIdOrderByApprovedAtDesc(String taskId);
}
