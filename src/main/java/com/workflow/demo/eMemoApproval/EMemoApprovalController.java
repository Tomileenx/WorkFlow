package com.workflow.demo.eMemoApproval;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@AllArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class EMemoApprovalController {
    private final EMemoApprovalService eMemoApprovalService;

    @PostMapping("/workflow/admin/create/e-memo/approval")
    public ResponseEntity<EmemoApprovalResponse> createEMemoApproval(
            @Valid @RequestBody EMemoApprovalRequest request
    ) {
        EmemoApprovalResponse response = eMemoApprovalService.createEMemoApproval(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/admin/update/e-memo/approval/{memoId}")
    public ResponseEntity<EmemoApprovalResponse> updateEMemoApproval(
            @PathVariable UUID memoId,
            @Valid @RequestBody EMemoApprovalRequest request
    ) {
        EmemoApprovalResponse response = eMemoApprovalService.updateEMemoApproval(memoId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/workflow/admin/delete/e-memo/approval/{memoId}")
    public ResponseEntity<Valid> deleteEMemoApproval(
            @PathVariable UUID memoId
    ) {
        eMemoApprovalService.deleteEMemoApproval(memoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/admin/e-memo/approval/{memoId}")
    public ResponseEntity<EmemoApprovalResponse> getEMemoApproval(
            @PathVariable UUID memoId
    ) {
        EmemoApprovalResponse response = eMemoApprovalService.getEmemoApproval(memoId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/e-memo/approvals")
    public ResponseEntity<Page<EmemoApprovalResponse>> getAllEMemoApprovals(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<EmemoApprovalResponse> ememoApprovalResponses =
                eMemoApprovalService.getAllEmemoApprovals(pageable);

        return ResponseEntity.ok(ememoApprovalResponses);
    }
}
