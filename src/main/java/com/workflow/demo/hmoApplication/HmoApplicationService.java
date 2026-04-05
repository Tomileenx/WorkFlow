package com.workflow.demo.hmoApplication;

import com.workflow.demo.config.FileStorageService;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.hmo.*;
import com.workflow.demo.user.User;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class HmoApplicationService {
    private final HmoApplicationRepo hmoApplicationRepo;
    private final HmoRepo hmoRepo;
    private final HmoApplicationMapper hmoApplicationMapper;
    private final FileStorageService fileStorageService;

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;

    @PreAuthorize("hasRole('EMPLOYEE')")
    @Transactional
    public HmoApplicationResponse addApplication(
            User user,
            HmoApplicationRequest request,
            MultipartFile hmoFormPath
    ) {
        if (hmoApplicationRepo.existsByUser_IdAndHmo_Id(user.getId(), request.hmoId())) {
            throw new AlreadyExists("Hmo application already exists");
        }

        validateFile(hmoFormPath);

        Hmo hmo = hmoRepo.findById(request.hmoId())
                .orElseThrow(() -> new NotFound(request.hmoId() + " not found"));

        HmoApplication hmoApplication = hmoApplicationMapper.toEntity(request);
        hmoApplication.setId(UUID.randomUUID());

        String bucket = "workflow-hmo-application";
        String filePath = uploadFile(hmoFormPath, hmoApplication.getId(), bucket);

        hmoApplication.setHmo(hmo);
        hmoApplication.setUser(user);
        hmoApplication.setHmoFormPath(filePath);
        hmoApplication.setOriginalFileName(hmoFormPath.getOriginalFilename());
        hmoApplication.setBucket(bucket);

        if (hmoApplication.getHmoFormPath() == null || bucket == null) {
            throw new IllegalStateException("Bucket or file path cannot be null");
        }

        HmoApplication saved = hmoApplicationRepo.save(hmoApplication);

        return applicationResponse(saved);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @Transactional
    public HmoApplicationResponse getApplication(User user, UUID id) {
        HmoApplication hmoApplication = hmoApplicationRepo.findByIdAndUser_Id(id, user.getId())
                .orElseThrow(() -> new NotFound("Hmo application not found"));

        return applicationResponse(hmoApplication);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @Transactional
    public Page<HmoApplicationResponse> getAllApplications(
            User user,
            Pageable pageable
    ) {
        if (pageable.getPageSize() > 20) {
            pageable = PageRequest.of(pageable.getPageNumber(), 20, pageable.getSort());
        }

        Page<HmoApplication> page = hmoApplicationRepo
                .findAllByUser_Id(pageable, user.getId());

        return page.map(this::applicationResponse);
    }

    private void validateFile(MultipartFile file) {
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

    private String uploadFile(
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

        String path = "hmo-application/" + hmoId + "/" + safeName + ".pdf";
        return fileStorageService.upload(file, bucket, path);
    }

    private HmoApplicationResponse applicationResponse(HmoApplication hmoApplication) {
        String signedUrl = fileStorageService.generateSignedUrl(
                hmoApplication.getBucket(),
                hmoApplication.getHmoFormPath()
        );

        return new HmoApplicationResponse(
                hmoApplication.getId(),
                new HmoSummaryResponse(
                        hmoApplication.getHmo().getId(),
                        hmoApplication.getHmo().getHmoServiceProvider()
                ),
                hmoApplication.getHmoFormPath(),
                signedUrl
        );
    }
}
