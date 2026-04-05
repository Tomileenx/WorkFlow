package com.workflow.demo.hmo;

import com.workflow.demo.config.FileStorageService;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.ondboardingDocuments.OnboardingDocument;
import com.workflow.demo.ondboardingDocuments.OnboardingMapper;
import com.workflow.demo.ondboardingDocuments.OnboardingRepo;
import com.workflow.demo.ondboardingDocuments.OnboardingResponse;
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
public class HmoService {
    private final HmoRepo hmoRepo;
    private final HmoMapper hmoMapper;
    private final FileStorageService fileStorageService;

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public HmoResponse addHmo(
            HmoRequest request,
            MultipartFile newEntrantFile,
            MultipartFile existingFile
    ) {
        if (hmoRepo.existsByHmoServiceProvider(request.hmoServiceProvider())) {
            throw new AlreadyExists(request.hmoServiceProvider() + " already exists");
        }

        validateFile(newEntrantFile);
        validateFile(existingFile);

        Hmo hmo = hmoMapper.toEntity(request);
        hmo.setId(UUID.randomUUID());

        String bucket = "workflow-hmo-files";
        String newEntrantPath = uploadFile(newEntrantFile, hmo.getId(), bucket);
        String existingPath = uploadFile(existingFile, hmo.getId(), bucket);

        hmo.setNewEntrantFormPath(newEntrantPath);
        hmo.setExistingEmployeeFormPath(existingPath);
        hmo.setBucket(bucket);

        hmoRepo.save(hmo);

        return hmoMapper.toResponse(hmo);
    }

    public HmoResponse updateHmo(
            UUID hmoId,
            HmoRequest request,
            MultipartFile newEntrantFile,
            MultipartFile existingFile
    ) {
        Hmo hmo = hmoRepo.findById(hmoId)
                .orElseThrow(() -> new NotFound(hmoId + " not found"));

        String bucket = "workflow-hmo-files";

        hmoMapper.updateEntityFromRequest(request, hmo);

        if (newEntrantFile != null && !newEntrantFile.isEmpty()) {
            validateFile(newEntrantFile);

            fileStorageService.delete(hmo.getBucket(),  hmo.getNewEntrantFormPath());

            String newEntrantPath = uploadFile(newEntrantFile, hmoId, bucket);
            hmo.setNewEntrantFormPath(newEntrantPath);
        }

        if (existingFile != null && !existingFile.isEmpty()) {
            validateFile(existingFile);

            fileStorageService.delete(hmo.getBucket(), hmo.getExistingEmployeeFormPath());

            String existingPath = uploadFile(existingFile, hmoId, bucket);
            hmo.setExistingEmployeeFormPath(existingPath);
        }

        hmo.setBucket(bucket);

        return hmoMapper.toResponse(hmo);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public HmoResponse getHmo(UUID hmoId) {
        Hmo hmo = hmoRepo.findById(hmoId)
                .orElseThrow(() -> new NotFound(hmoId + " not found"));

        return hmoMapper.toResponse(hmo);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public Page<HmoResponse> getAllHmo(
            Pageable pageable
    ) {
        Page<Hmo> page = hmoRepo.findAll(pageable);

        return page.map(hmoMapper::toResponse);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public void deleteHmo(UUID hmoId) {
        Hmo hmo = hmoRepo.findById(hmoId)
                .orElseThrow(() -> new NotFound(hmoId + " not found"));

        fileStorageService.delete(hmo.getBucket(), hmo.getNewEntrantFormPath());
        fileStorageService.delete(hmo.getBucket(), hmo.getExistingEmployeeFormPath());

        hmoRepo.delete(hmo);
    }

    public void validateFile(MultipartFile file) {
        if (file == null ||file.isEmpty()) {
            throw new IllegalStateException("File cannot be empty");
        }

        String fileName = file.getOriginalFilename();
        String contentType = file.getContentType();

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException("File size cannot be greater than 10mb");
        }

        boolean isPdfMine = "application/pdf".equals(contentType);
        boolean isPdfExtension = fileName != null
                && fileName.toLowerCase().endsWith(".pdf");

        if (!isPdfMine || !isPdfExtension) {
            throw new IllegalArgumentException("Only PDF files are allowed");
        }
    }

    public String uploadFile(
            MultipartFile file,
            UUID hmoId,
            String bucket
    ) {
        String originalFileName = Optional.ofNullable(file.getOriginalFilename())
                .orElse("unknown");

        int dotIndex = originalFileName.lastIndexOf(".");
        String documentName = (dotIndex > 0)
                ? originalFileName.substring(0, dotIndex)
                : originalFileName;

        String safeName = documentName.replaceAll("\\s+", "_");

        String path = "hmo-files/" + hmoId + "/" + UUID.randomUUID() + "_" + safeName + ".pdf";
        return fileStorageService.upload(file, bucket, path);
    }
}
