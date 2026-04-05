package com.workflow.demo.staffExitApproval;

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
public class StaffExitController {
    private final StaffExitService staffExitService;

    @PostMapping("/workflow/hr/create/staff/exit/approval")
    public ResponseEntity<StaffExitResponse> createStaffExit(
            @Valid @RequestBody StaffExitRequest request
    ) {
        StaffExitResponse response = staffExitService.createStaffExit(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/hr/update/staff/exit/approval/{id}")
    public ResponseEntity<StaffExitResponse> updateStaffExit(
            @PathVariable UUID id,
            @Valid @RequestBody StaffExitRequest request
    ) {
        StaffExitResponse response = staffExitService.updateStaffExit(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/staff/exit/approval/{id}")
    public ResponseEntity<StaffExitResponse> getStaffExit(
            @PathVariable UUID id
    ) {
        StaffExitResponse response = staffExitService.getStaffExit(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/staff/exit/approval")
    public ResponseEntity<Page<StaffExitResponse>> getAllStaffExit(
            @ParameterObject
            @PageableDefault(
                    page = 0,
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.ASC
            )
            Pageable pageable
    ) {
        Page<StaffExitResponse> responses =
                staffExitService.getAllStaffExit(pageable);

        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/workflow/hr/delete/staff/exit/approval/{id}")
    public ResponseEntity<Void> deleteStaffExit(
            @PathVariable UUID id
    ) {
        staffExitService.deleteStaffExit(id);
        return ResponseEntity.noContent().build();
    }
}
