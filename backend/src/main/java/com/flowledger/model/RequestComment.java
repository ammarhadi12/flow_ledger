package com.flowledger.model;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;

@Entity
@Table(name = "request_comments")
public class RequestComment {
    
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "comment_id", length = 36)
    private String commentId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id", nullable = false)
    private Request request;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commented_by", nullable = false)
    private User commentedBy;
    
    @Column(name = "comment", nullable = false, columnDefinition = "TEXT")
    private String comment;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    // Constructors
    public RequestComment() {}
    
    public RequestComment(Request request, User commentedBy, String comment) {
        this.request = request;
        this.commentedBy = commentedBy;
        this.comment = comment;
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public String getCommentId() {
        return commentId;
    }
    
    public void setCommentId(String commentId) {
        this.commentId = commentId;
    }
    
    public Request getRequest() {
        return request;
    }
    
    public void setRequest(Request request) {
        this.request = request;
    }
    
    public User getCommentedBy() {
        return commentedBy;
    }
    
    public void setCommentedBy(User commentedBy) {
        this.commentedBy = commentedBy;
    }
    
    public String getComment() {
        return comment;
    }
    
    public void setComment(String comment) {
        this.comment = comment;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    // Helper methods
    public String getCommentedByName() {
        return commentedBy != null ? commentedBy.getFullName() : null;
    }
    
    public String getCommentedByEmail() {
        return commentedBy != null ? commentedBy.getEmail() : null;
    }
    
    public String getCommentSummary() {
        if (comment == null) return "";
        return comment.length() > 100 ? comment.substring(0, 100) + "..." : comment;
    }
}

