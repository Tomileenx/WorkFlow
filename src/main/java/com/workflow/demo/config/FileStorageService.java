package com.workflow.demo.config;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {
    String upload(MultipartFile file, String bucket, String path);

    void delete(String bucket, String path);

    String generateSignedUrl(String bucket, String path);
}
