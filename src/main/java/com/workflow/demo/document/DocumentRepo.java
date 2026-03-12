package com.workflow.demo.document;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DocumentRepo extends JpaRepository<Document, UUID> {
    boolean existsByOriginalFileName(String originalFileName);
}
