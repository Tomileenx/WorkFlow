package com.workflow.demo.readingList;

import java.util.UUID;

public record ReadingListResponse(
        UUID id,
        String title,
        String filePath,
        String bucket,
        String contentType,
        String originalFileName
) {
}
