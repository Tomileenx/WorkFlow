package com.workflow.demo.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;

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
    public String upload(MultipartFile file, String bucket, String path) {
        try {
            String uploadUrl = supabaseProperties.getUrl() +
                    "/storage/v1/object/" +
                    bucket +
                    "/" + path;

            URI uri = URI.create(uploadUrl);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setBearerAuth(supabaseProperties.getApiKey());
            headers.set("apiKey", supabaseProperties.getApiKey());

            HttpEntity<byte[]> request = new HttpEntity<>(file.getBytes(), headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    uri,
                    HttpMethod.PUT,
                    request,
                    String.class
            );

            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Upload failed: " + response.getBody());
            }

            log.info("File uploaded: bucket={} path={}", bucket, path);

            return path;

        } catch (Exception e) {
            throw new RuntimeException("File upload failed", e);
        }
    }

    @Override
    public void delete(String bucket, String path) {
        try {
            String deleteUrl = supabaseProperties.getUrl() +
                    "/storage/v1/object/" +
                    bucket +
                    "/" + path;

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
            log.warn("File not found in Supabase: {}", path);
        } catch (Exception ex) {
            log.error("Error deleting file from Supabase: {}", path, ex);
        }
    }

    @Override
    public String generateSignedUrl(String bucket, String path) {
        try {
            String signedUrlEndpoint = supabaseProperties.getUrl() +
                    "/storage/v1/object/sign/"
                    + bucket + "/"
                    + path;

            URI uri = URI.create(signedUrlEndpoint);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(supabaseProperties.getApiKey());
            headers.set("apiKey", supabaseProperties.getApiKey());

            String body = """
            {
                "expiresIn": 600
            }
            """;

            HttpEntity<String> entity = new HttpEntity<>(body, headers);

            ResponseEntity<SignedUrlResponse> response = restTemplate.exchange(
                    uri,
                    HttpMethod.POST,
                    entity,
                    SignedUrlResponse.class
            );

            if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
                throw new RuntimeException("Failed to generate signed URL");
            }

            String signedPath = response.getBody().getSignedUrl();

            if (signedPath == null) {
                throw new RuntimeException("Supabase returned null signed URL");
            }

            String fullUrl = supabaseProperties.getUrl() + "/storage/v1" + signedPath;

            log.info("Generated signed URL: {}", fullUrl);

            return fullUrl;


        } catch (Exception e) {
            throw new RuntimeException("Failed to generate signed URL", e);
        }
    }

//    private String getExtension(String filename) {
//        if (filename == null || !filename.contains(".")) {
//            return "bin";
//        }
//        return filename.substring(filename.lastIndexOf(".") + 1);
//    }
//
//    private String ensureExtension(String path, String extension) {
//        if (path.endsWith("." + extension)) {
//            return path;
//        }
//        return path + "." + extension;
//    }

//    private String resolveMimeType(String extension) {
//
//        return switch (extension.toLowerCase()) {
//            case "pdf" -> "application/pdf";
//            case "doc" -> "application/msword";
//            case "docx" -> "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
//            case "png" -> "image/png";
//            case "jpg", "jpeg" -> "image/jpeg";
//            default -> throw new IllegalArgumentException("Unsupported file type");
//        };
//    }
}
