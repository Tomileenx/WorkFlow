package com.workflow.demo.document;

import java.util.UUID;

public record DocumentResponse(
        UUID id,
        String name,
        String description,
        String fileUrl,
        String originalFileName,
        String storedFileName
) {
}
