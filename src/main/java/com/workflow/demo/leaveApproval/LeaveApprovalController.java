package com.workflow.demo.leaveApproval;

import com.workflow.demo.designation.DesignationResponse;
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
public class LeaveApprovalController {
    private final LeaveApprovalService leaveApprovalService;

    @PostMapping("/workflow/admin/create/leave/approval")
    public ResponseEntity<LeaveApprovalResponse> createLeaveApproval(
            @Valid @RequestBody LeaveApprovalRequest request
    ) {
        LeaveApprovalResponse response = leaveApprovalService.createLeaveApproval(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/admin/update/leave/approval/{id}")
    public ResponseEntity<LeaveApprovalResponse> updateLeaveApproval(
            @PathVariable UUID id,
            @Valid @RequestBody LeaveApprovalRequest request
    ) {
        LeaveApprovalResponse response = leaveApprovalService.updateLeaveApproval(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/workflow/admin/delete/leave/approval/{id}")
    public ResponseEntity<Void> deleteLeaveApproval(
            @PathVariable UUID id
    ) {
        leaveApprovalService.deleteLeaveApproval(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/admin/leave/approval/{id}")
    public ResponseEntity<LeaveApprovalResponse> getLeaveApproval(
          @PathVariable UUID id
    ) {
        LeaveApprovalResponse response = leaveApprovalService.getLeaveApproval(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/leave/approvals")
    public ResponseEntity<Page<LeaveApprovalResponse>> getAllLeaveApprovals(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<LeaveApprovalResponse> leaveApprovalResponses =
                leaveApprovalService.getAllLeaveApprovals(pageable);
        return ResponseEntity.ok(leaveApprovalResponses);
    }
}
