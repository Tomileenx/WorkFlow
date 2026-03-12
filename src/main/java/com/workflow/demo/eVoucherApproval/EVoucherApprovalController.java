package com.workflow.demo.eVoucherApproval;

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
public class EVoucherApprovalController {
    private final EVoucherApprovalService eVoucherApprovalService;

    @PostMapping("/workflow/admin/create/e-voucher/approval")
    public ResponseEntity<EVoucherApprovalResponse> createEVoucherApproval(
            @Valid @RequestBody EVoucherApprovalRequest request
    ) {
        EVoucherApprovalResponse response =
                eVoucherApprovalService.createEVoucherApproval(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/admin/update/e-voucher/approval/{eVoucherId}")
    public ResponseEntity<EVoucherApprovalResponse> updateEVoucherApproval(
            @PathVariable UUID eVoucherId,
            @Valid @RequestBody EVoucherApprovalRequest request
    ) {
        EVoucherApprovalResponse response =
                eVoucherApprovalService.updateEVoucherApproval(eVoucherId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/workflow/admin/delete/e-voucher/approval/{eVoucherId}")
    public ResponseEntity<Void> deleteEVoucherApproval(
            @PathVariable UUID eVoucherId
    ) {
        eVoucherApprovalService.deleteEVoucherApproval(eVoucherId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/admin/e-voucher/approval/{eVoucherId}")
    public ResponseEntity<EVoucherApprovalResponse> getEVoucherApproval(
            @PathVariable UUID eVoucherId
    ) {
        EVoucherApprovalResponse response =
                eVoucherApprovalService.getEVoucherApproval(eVoucherId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/e-voucher/approvals")
    public ResponseEntity<Page<EVoucherApprovalResponse>> getAllEMemoApprovals(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<EVoucherApprovalResponse> eVoucherApprovalResponses =
                eVoucherApprovalService.getAllEVoucherApproval(pageable);
        return ResponseEntity.ok(eVoucherApprovalResponses);
    }
}
