package com.workflow.demo.memo;

import com.workflow.demo.config.FileStorageService;
import com.workflow.demo.department.Department;
import com.workflow.demo.department.DepartmentRepo;
import com.workflow.demo.document.*;
import com.workflow.demo.enumFolder.MemoStatus;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

@Service
@AllArgsConstructor
public class MemoService {
    private final MemoRepo memoRepo;
    private final MemoMapper memoMapper;
    private final DocumentMapper documentMapper;
    private final DocumentRepo documentRepo;
    private final DepartmentRepo departmentRepo;
    private final FileStorageService fileStorageService;

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public MemoResponse createMemo(MemoRequest request, List<MultipartFile> files) {
        if (memoRepo.existsByMemoTitleIgnoreCase(request.memoTitle())) {
            throw new AlreadyExists(request.memoTitle() + " already exists");
        }

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + " not found"));


        Memo memo = memoMapper.toEntity(request);
        memo.setDepartment(department);
        memo.setStatus(MemoStatus.DRAFT);

        fileUploads(memo, files, request.documents());

        Memo savedMemo = memoRepo.save(memo);

        return memoMapper.toResponse(savedMemo);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public MemoResponse editMemo(
            UUID memoId,
            MemoUpdateRequest request,
            List<MultipartFile> files

    ) {
        Memo memo = memoRepo.findById(memoId)
                .orElseThrow(() -> new NotFound(memoId + "not found"));

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + " not found"));

        memoMapper.updateEntityFromRequest(request, memo);
        memo.setDepartment(department);
        memo.setStatus(MemoStatus.DRAFT);

        if (memo.getStatus() != MemoStatus.DRAFT && memo.getStatus() != MemoStatus.REJECTED) {
            throw new IllegalArgumentException("Only draft or rejected memos can be edited");
        }

        if (request.removeDocumentIds() != null) {
            if (request.removeDocumentIds().isEmpty()) {
                List<Document> allDocs = new ArrayList<>(memo.getDocuments());

                for (Document document : allDocs) {
                    fileStorageService.delete(document.getStoredFileName());

                    memo.getDocuments().remove(document);
                }
            } else {
                for (UUID documentId : request.removeDocumentIds()) {
                    Document document = documentRepo.findById(documentId)
                            .orElseThrow(() -> new NotFound(documentId + " not found"));

                    fileStorageService.delete(document.getStoredFileName());

                    memo.getDocuments().remove(document);
                }
            }
        }

        fileUploads(memo, files, request.newDocuments());

        Memo updatedMemo = memoRepo.save(memo);

        return memoMapper.toResponse(updatedMemo);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public MemoResponse getMemo(UUID memoId) {
        Memo memo = memoRepo.findById(memoId)
                .orElseThrow(() -> new NotFound(memoId + " not found"));

        return memoMapper.toResponse(memo);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public Page<MemoResponse> getAllMemos(Pageable pageable) {
        Page<Memo> page = memoRepo.findAll(pageable);

        return page.map(memoMapper::toResponse);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public void submitMemo(UUID memoId) {
        Memo memo = memoRepo.findById(memoId)
                .orElseThrow(() -> new NotFound(memoId + " not found"));

        if (memo.getStatus() != MemoStatus.DRAFT) {
            throw new IllegalStateException("Only draft memos can be submitted");
        }

        if (memo.getDocuments().isEmpty()) {
            throw new IllegalStateException("Memo must have at least one document");
        }

        memo.setStatus(MemoStatus.SUBMITTED);

        memoRepo.save(memo);
    }

    @Transactional
    public void deleteMemo(UUID memoId) {
        Memo memo = memoRepo.findById(memoId)
                .orElseThrow(() -> new RuntimeException("Memo not found: " + memoId));

        if (memo.getDocuments() != null) {
            List<Document> documents = new ArrayList<>(memo.getDocuments());

            for (Document doc :documents) {
                fileStorageService.delete(doc.getStoredFileName());

                memo.getDocuments().remove(doc);
            }
        }

        memoRepo.delete(memo);
    }

    private void fileUploads(
            Memo memo,
            List<MultipartFile> files,
            List<SingleDocumentRequest> documentRequests
    ) {
        if (files == null || files.isEmpty()) {
            return;
        }

        if (documentRequests == null || documentRequests.size() != files.size()) {
            throw new IllegalArgumentException("Each uploaded file requires a corresponding document");
        }

        for (int i = 0; i < files.size(); i++) {
            MultipartFile file = files.get(i);

            SingleDocumentRequest docRequest = documentRequests.get(i);

            boolean exists = memo.getDocuments().stream()
                    .anyMatch(d -> d.getOriginalFileName().equals(file.getOriginalFilename()));

            if (exists) {
                throw new AlreadyExists("Document " + file.getOriginalFilename() + " already exists");
            }

            if (file.isEmpty()) {
                throw new IllegalArgumentException("File cannot be empty");
            }

            if (file.getSize() > MAX_FILE_SIZE) {
                throw new IllegalArgumentException(
                        file.getOriginalFilename() + " cannot be greater than 10mb"
                );
            }

            String originalFileName = file.getOriginalFilename();

            if (originalFileName == null || !originalFileName.contains(".")) {
                throw new IllegalArgumentException("Invalid file name");
            }

            String storedFileName = fileStorageService.upload(file);

            Document document = documentMapper.toEntity(docRequest);
            document.setOriginalFileName(originalFileName);
            document.setStoredFileName(storedFileName);
            document.setFileUrl(storedFileName);
            document.setSize(file.getSize());
            document.setContentType(file.getContentType());

            memo.addDocument(document);
        }
    }
}
