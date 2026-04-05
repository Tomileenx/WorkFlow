package com.workflow.demo.ondboardingDocuments;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OnboardingRepo extends JpaRepository<OnboardingDocument, UUID> {
    boolean existsByOriginalFileName(String originalFileName);
}
