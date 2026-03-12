package com.workflow.demo.config;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupabaseFileStorageService implements FileStorageService {
    private final SupabaseProperties supabaseProperties;
    private final RestTemplate restTemplate = new RestTemplate();

    private static final Logger log = LoggerFactory.getLogger(SupabaseFileStorageService.class);

    @PostConstruct
    public void validateConfiguration() {
        if (supabaseProperties.getUrl() == null || !supabaseProperties.getUrl().startsWith("https://")) {
            throw new IllegalStateException("Supabase URL must be HTTPS");
        }

        URI uri = URI.create(supabaseProperties.getUrl());
        if (!uri.getHost().endsWith("supabase.co")) {
            throw new IllegalStateException("Invalid Supabase host");
        }
    }


    @Override
    public String upload(MultipartFile file) {
        try {
            String extension = getExtension(file.getOriginalFilename());
            String fileName = UUID.randomUUID() + "." + extension;

            String uploadUrl = supabaseProperties.getUrl() +
                    "/storage/v1/object/" +
                    supabaseProperties.getBucket() +
                    "/" + fileName;

            URI uri = URI.create(uploadUrl);

            String mimeType = resolveMimeType(extension);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType(mimeType));
            headers.setBearerAuth(supabaseProperties.getApiKey());
            headers.set("apiKey", supabaseProperties.getApiKey());

            HttpEntity<byte[]> request = new HttpEntity<>(file.getBytes(), headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    uri,
                    HttpMethod.POST,
                    request,
                    String.class
            );

            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Upload failed: " + response.getBody());
            }

            return fileName;

        } catch (Exception e) {
            throw new RuntimeException("File upload failed", e);
        }
    }

    @Override
    public void delete(String storedFileName) {
        try {
            String deleteUrl = supabaseProperties.getUrl() +
                    "/storage/v1/object/" +
                    supabaseProperties.getBucket() +
                    "/" + storedFileName;

            URI uri = URI.create(deleteUrl);

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(supabaseProperties.getApiKey());
            headers.set("apiKey", supabaseProperties.getApiKey());

            HttpEntity<Void> request = new HttpEntity<>(headers);

            restTemplate.exchange(
                    uri,
                    HttpMethod.DELETE,
                    request,
                    String.class
            );
        } catch (HttpClientErrorException.NotFound ex) {
            log.warn("File not found in Supabase: {}", storedFileName);
        } catch (Exception ex) {
            log.error("Error deleting file from Supabase: {}", storedFileName, ex);
        }
    }


    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "bin";
        }
        return filename.substring(filename.lastIndexOf(".") + 1);
    }

    private String resolveMimeType(String extension) {

        return switch (extension.toLowerCase()) {
            case "pdf" -> "application/pdf";
            case "doc" -> "application/msword";
            case "docx" -> "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case "png" -> "image/png";
            case "jpg", "jpeg" -> "image/jpeg";
            default -> throw new IllegalArgumentException("Unsupported file type");
        };
    }
}
