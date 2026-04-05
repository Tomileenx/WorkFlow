package com.workflow.demo.ondboardingDocuments;

import com.workflow.demo.candidateOffer.CandidateOffer;
import com.workflow.demo.candidateOffer.CandidateOfferResponse;
import com.workflow.demo.config.FileStorageService;
import com.workflow.demo.document.Document;
import com.workflow.demo.enumFolder.CandidateStatus;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class OnboardingService {
    private final OnboardingRepo onboardingRepo;
    private final OnboardingMapper onboardingMapper;
    private final FileStorageService fileStorageService;

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public OnboardingResponse addDocument(MultipartFile file) {
        if (file == null ||file.isEmpty()) {
            throw new IllegalStateException("File cannot be empty");
        }

        String fileName = file.getOriginalFilename();
        String contentType = file.getContentType();

        if (onboardingRepo.existsByOriginalFileName(file.getOriginalFilename())) {
            throw new AlreadyExists(file.getOriginalFilename() + " already exists");
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException("File size cannot be greater than 10mb");
        }

        boolean isPdfMine = "application/pdf".equals(contentType);
        boolean isPdfExtension = fileName != null
                && fileName.toLowerCase().endsWith(".pdf");

        if (!isPdfMine || !isPdfExtension) {
            throw new IllegalArgumentException("Only PDF files are allowed");
        }

        String originalFileName = Optional.ofNullable(file.getOriginalFilename())
                .orElse("unknown");

        OnboardingDocument document = new OnboardingDocument();

        document.setId(UUID.randomUUID());

        String bucket = "workflow-onboarding-docs";

        int dotIndex = originalFileName.lastIndexOf(".");
        String documentName = (dotIndex > 0)
                ? originalFileName.substring(0, dotIndex)
                : originalFileName;

        String safeName = documentName.replaceAll("\\s+", "_");

        String path = "onboarding-docs/" + document.getId() + "/" + safeName + ".pdf";
        String storedPath = fileStorageService.upload(file, bucket, path);

        document.setDocument(documentName);
        document.setSize(file.getSize());
        document.setContentType(file.getContentType());
        document.setOriginalFileName(originalFileName);
        document.setBucket(bucket);
        document.setFilePath(storedPath);

        onboardingRepo.save(document);

        return onboardingMapper.toResponse(document);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public OnboardingResponse getDocument(UUID documentId) {
        OnboardingDocument onboarding = onboardingRepo.findById(documentId)
                .orElseThrow(() -> new NotFound(documentId + " not found"));

        return onboardingMapper.toResponse(onboarding);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public Page<OnboardingResponse> getAllDocuments(
            Pageable pageable
    ) {
        Page<OnboardingDocument> page = onboardingRepo.findAll(pageable);

        return page.map(onboardingMapper::toResponse);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public void deleteDocument(UUID documentId) {
        OnboardingDocument onboarding = onboardingRepo.findById(documentId)
                .orElseThrow(() -> new NotFound(documentId + " not found"));

        fileStorageService.delete(onboarding.getBucket(), onboarding.getFilePath());

        onboardingRepo.delete(onboarding);
    }
}
