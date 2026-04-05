package com.workflow.demo.document;

import java.util.UUID;

public record DocumentResponse(
        UUID id,
        String name,
        String description,
        String filePath,
        String bucket,
        String originalFileName
) {
}
