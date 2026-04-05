package com.workflow.demo.exitApproval;

import com.workflow.demo.staffExitApproval.StaffExitRequest;
import com.workflow.demo.staffExitApproval.StaffExitResponse;
import com.workflow.demo.staffExitApproval.StaffExitService;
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
public class ExitController {
    private final ExitService exitService;

    @PostMapping("/workflow/hr/create/exit/approval")
    public ResponseEntity<ExitResponse> createExit(
            @Valid @RequestBody ExitRequest request
    ) {
        ExitResponse response = exitService.createExit(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/hr/update/exit/approval/{id}")
    public ResponseEntity<ExitResponse> updateExit(
            @PathVariable UUID id,
            @Valid @RequestBody ExitRequest request
    ) {
        ExitResponse response = exitService.updateExit(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/exit/approval/{id}")
    public ResponseEntity<ExitResponse> getExit(
            @PathVariable UUID id
    ) {
        ExitResponse response = exitService.getExit(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/exit/approval")
    public ResponseEntity<Page<ExitResponse>> getAllExit(
            @ParameterObject
            @PageableDefault(
                    page = 0,
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.ASC
            )
            Pageable pageable
    ) {
        Page<ExitResponse> responses =
                exitService.getAllExit(pageable);

        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/workflow/hr/delete/exit/approval/{id}")
    public ResponseEntity<Void> deleteStaffExit(
            @PathVariable UUID id
    ) {
        exitService.deleteExit(id);
        return ResponseEntity.noContent().build();
    }
}
