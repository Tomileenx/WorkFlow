package com.workflow.demo.ondboardingDocuments;

import java.util.UUID;

public record OnboardingResponse(
        UUID id,
        String document,
        String filePath,
        String bucket,
        String contentType,
        String originalFileName
) {
}
