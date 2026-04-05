package com.workflow.demo.readingList;

import com.workflow.demo.config.FileStorageService;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.ondboardingDocuments.*;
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
public class ReadingListService {
    private final ReadingListRepo readingListRepo;
    private final ReadingListMapper readingListMapper;
    private final FileStorageService fileStorageService;

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public ReadingListResponse addList(MultipartFile file) {
        if (file == null ||file.isEmpty()) {
            throw new IllegalStateException("File cannot be empty");
        }

        String fileName = file.getOriginalFilename();
        String contentType = file.getContentType();

        if (readingListRepo.existsByOriginalFileName(file.getOriginalFilename())) {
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

        ReadingList list = new ReadingList();

        list.setId(UUID.randomUUID());

        String bucket = "workflow-reading-list";

        int dotIndex = originalFileName.lastIndexOf(".");
        String title = (dotIndex > 0)
                ? originalFileName.substring(0, dotIndex)
                : originalFileName;

        String safeTitle = title.replaceAll("\\s+", "_");

        String path = "reading-list/" +
                list.getId() + "/" + safeTitle + ".pdf";
        String storedPath = fileStorageService.upload(file, bucket, path);

        list.setTitle(title);
        list.setSize(file.getSize());
        list.setContentType(file.getContentType());
        list.setOriginalFileName(originalFileName);
        list.setBucket(bucket);
        list.setFilePath(storedPath);

        readingListRepo.save(list);

        return readingListMapper.toResponse(list);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public ReadingListResponse getList(UUID listId) {
        ReadingList list = readingListRepo.findById(listId)
                .orElseThrow(() -> new NotFound(listId + " not found"));

        return readingListMapper.toResponse(list);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public Page<ReadingListResponse> getAllLists(
            Pageable pageable
    ) {
        Page<ReadingList> page = readingListRepo.findAll(pageable);
        return page.map(readingListMapper::toResponse);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public void deleteList(UUID listId) {
        ReadingList list = readingListRepo.findById(listId)
                .orElseThrow(() -> new NotFound(listId + " not found"));

        fileStorageService.delete(list.getBucket(), list.getFilePath());

        readingListRepo.delete(list);
    }
}
