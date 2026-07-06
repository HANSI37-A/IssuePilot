ALTER TABLE issue
    ADD CONSTRAINT chk_issue_status
    CHECK (status IN ('TODO', 'IN_PROGRESS', 'IN_REVIEW', 'DONE'));

ALTER TABLE issue
    ADD CONSTRAINT chk_issue_priority
    CHECK (priority IN ('LOW', 'MEDIUM', 'HIGH', 'CRITICAL'));