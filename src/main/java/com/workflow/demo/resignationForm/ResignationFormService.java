package com.workflow.demo.resignationForm;

import com.workflow.demo.config.FileStorageService;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.hmo.Hmo;
import com.workflow.demo.hmoApplication.HmoApplication;
import com.workflow.demo.hmoApplication.HmoApplicationRequest;
import com.workflow.demo.hmoApplication.HmoApplicationResponse;
import com.workflow.demo.readingList.ReadingList;
import com.workflow.demo.readingList.ReadingListMapper;
import com.workflow.demo.readingList.ReadingListRepo;
import com.workflow.demo.readingList.ReadingListResponse;
import com.workflow.demo.user.User;
import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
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
public class ResignationFormService {
    private final ResignationFormRepo resignationFormRepo;
    private final ResignationFormMapper resignationFormMapper;
    private final FileStorageService fileStorageService;

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;

    @PreAuthorize("hasRole('EMPLOYEE')")
    @Transactional
    public ResignationFormResponse createForm(
            User user,
            ResignationFormRequest request,
            MultipartFile resignationLetterPath
    ) {
        if (resignationFormRepo.existsByUser_Id(user.getId())) {
            throw new AlreadyExists("Resignation form already exists");
        }

        validateFile(resignationLetterPath);

        ResignationForm form = resignationFormMapper.toEntity(request);
        form.setId(UUID.randomUUID());

        String bucket = "workflow-resignation-letter";
        String filePath = uploadFile(resignationLetterPath, form.getId(), bucket);

        if (filePath == null) {
            throw new IllegalStateException("File upload failed");
        }

        try {
            form.setUser(user);
            form.setResignationLetterPath(filePath);
            form.setOriginalFileName(resignationLetterPath.getOriginalFilename());
            form.setBucket(bucket);

            ResignationForm saved = resignationFormRepo.save(form);
            return resignationFormMapper.toResponse(saved);
        } catch (DataIntegrityViolationException ex) {
            throw new AlreadyExists("Resignation form already exists");
        }
    }

//    @PreAuthorize("hasRole('EMPLOYEE')")
//    @Transactional
//    public ResignationFormResponse getForm(User user) {
//        ResignationForm form = resignationFormRepo.findByUser_Id(user.getId())
//                .orElseThrow(() -> new NotFound("Resignation form not found"));
//
//        return resignationFormMapper.toResponse(form);
//    }
//
//    @PreAuthorize("hasRole('EMPLOYEE')")
//    @Transactional
//    public Page<HmoApplicationResponse> getAllApplications(
//            User user,
//            Pageable pageable
//    ) {
//        if (pageable.getPageSize() > 20) {
//            pageable = PageRequest.of(pageable.getPageNumber(), 20, pageable.getSort());
//        }
//
//        Page<HmoApplication> page = hmoApplicationRepo
//                .findAllByUser_Id(pageable, user.getId());
//
//        return page.map(this::applicationResponse);
//    }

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

        String path = "resignation-letter/" + hmoId + "/" + safeName + ".pdf";
        return fileStorageService.upload(file, bucket, path);
    }
}
