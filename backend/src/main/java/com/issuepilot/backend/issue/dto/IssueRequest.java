package com.issuepilot.backend.issue.dto;

import com.issuepilot.backend.issue.IssuePriority;
import com.issuepilot.backend.issue.IssueStatus;

import jakarta.validation.constraints.NotBlank;

public class IssueRequest {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    private IssueStatus status;

    private IssuePriority priority;

    // Getters and setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public IssueStatus getStatus() { return status; }
    public void setStatus(IssueStatus status) { this.status = status; }

    public IssuePriority getPriority() { return priority; }
    public void setPriority(IssuePriority priority) { this.priority = priority; }
}