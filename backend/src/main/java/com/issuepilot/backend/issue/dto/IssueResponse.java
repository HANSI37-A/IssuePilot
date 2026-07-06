package com.issuepilot.backend.issue.dto;

import java.time.LocalDateTime;

import com.issuepilot.backend.issue.Issue;
import com.issuepilot.backend.issue.IssuePriority;
import com.issuepilot.backend.issue.IssueStatus;

public class IssueResponse {

    private Long id;
    private String title;
    private String description;
    private IssueStatus status;
    private IssuePriority priority;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static IssueResponse fromEntity(Issue issue) {
        IssueResponse response = new IssueResponse();
        response.id = issue.getId();
        response.title = issue.getTitle();
        response.description = issue.getDescription();
        response.status = issue.getStatus();
        response.priority = issue.getPriority();
        response.createdAt = issue.getCreatedAt();
        response.updatedAt = issue.getUpdatedAt();
        return response;
    }

    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public IssueStatus getStatus() { return status; }
    public IssuePriority getPriority() { return priority; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}