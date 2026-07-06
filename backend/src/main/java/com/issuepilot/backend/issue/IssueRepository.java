package com.issuepilot.backend.issue;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRepository extends JpaRepository<Issue, Long> {
    // Spring Data JPA gives you save, findById, findAll, deleteById, etc. for free
    // We'll add custom queries (e.g., findByStatus) here in Phase 2 for the Kanban board
}