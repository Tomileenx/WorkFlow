package com.workflow.demo.memo;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.AllArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class MemoController {
    private final MemoService memoService;

    @PostMapping(
         value = "/workflow/admin/create/memo",
         consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<MemoResponse> createMemo(
            @RequestPart("memo") MemoRequest request,
            @RequestPart(value = "files", required = false) List<MultipartFile> files
    ) {
        MemoResponse response = memoService.createMemo(request, files);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping(
            value = "workflow/admin/update/memo/{memoId}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<MemoResponse> updateMemo(
            @PathVariable UUID memoId,
            @RequestPart("memo") MemoUpdateRequest request,
            @RequestPart(value = "files", required = false) List<MultipartFile> files
    ) {
        MemoResponse response = memoService.editMemo(memoId, request, files);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("workflow/admin/submit/memo/{memoId}")
    public ResponseEntity<String> submitMemo(
            @PathVariable UUID memoId
    ) {
        memoService.submitMemo(memoId);
        return ResponseEntity.ok(
                "Memo submitted successfully"
        );
    }

    @GetMapping("workflow/admin/memo/{memoId}")
    public ResponseEntity<MemoResponse> getMemo(
            @PathVariable UUID memoId
    ) {
        MemoResponse response = memoService.getMemo(memoId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/memos")
    public ResponseEntity<Page<MemoResponse>> getAllMemos(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<MemoResponse> memoResponses = memoService.getAllMemos(pageable);
        return ResponseEntity.ok(memoResponses);
    }

    @DeleteMapping("workflow/admin/delete/memo/{memoId}")
    public ResponseEntity<Void> deleteMemo(
            @PathVariable UUID memoId
    ) {
        memoService.deleteMemo(memoId);
        return ResponseEntity.noContent().build();
    }
}
