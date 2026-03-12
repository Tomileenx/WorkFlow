package com.workflow.demo.document;

import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public record SingleDocumentRequest(
        String name,
        String description
) {
}
