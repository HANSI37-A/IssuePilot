package com.issuepilot.backend.issue;

import com.issuepilot.backend.issue.dto.IssueRequest;
import com.issuepilot.backend.issue.dto.IssueResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IssueService {

    private final IssueRepository issueRepository;

    public IssueService(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    public List<IssueResponse> getAllIssues() {
        return issueRepository.findAll().stream()
                .map(IssueResponse::fromEntity)
                .toList();
    }

    public IssueResponse getIssueById(Long id) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException(id));
        return IssueResponse.fromEntity(issue);
    }

    public IssueResponse createIssue(IssueRequest request) {
        Issue issue = new Issue();
        issue.setTitle(request.getTitle());
        issue.setDescription(request.getDescription());
        if (request.getStatus() != null) issue.setStatus(request.getStatus());
        if (request.getPriority() != null) issue.setPriority(request.getPriority());

        Issue saved = issueRepository.save(issue);
        return IssueResponse.fromEntity(saved);
    }

    public IssueResponse updateIssue(Long id, IssueRequest request) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException(id));

        issue.setTitle(request.getTitle());
        issue.setDescription(request.getDescription());
        if (request.getStatus() != null) issue.setStatus(request.getStatus());
        if (request.getPriority() != null) issue.setPriority(request.getPriority());

        Issue updated = issueRepository.save(issue);
        return IssueResponse.fromEntity(updated);
    }

    public void deleteIssue(Long id) {
        if (!issueRepository.existsById(id)) {
            throw new IssueNotFoundException(id);
        }
        issueRepository.deleteById(id);
    }
}