package com.workflow.demo.config;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {
    String upload(MultipartFile file);

    void delete(String fileName);
}
