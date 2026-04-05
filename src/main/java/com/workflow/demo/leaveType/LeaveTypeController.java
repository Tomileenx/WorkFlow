package com.workflow.demo.leaveType;


import com.workflow.demo.level.LevelRequest;
import com.workflow.demo.level.LevelResponse;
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
public class LeaveTypeController {
    private final LeaveTypeService typeService;

    @PostMapping("/workflow/hr/create/leave/type")
    public ResponseEntity<LeaveTypeResponse> createType(
            @Valid @RequestBody LeaveTypeRequest request
    ) {
        LeaveTypeResponse response = typeService.createType(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/hr/update/leave/type/{typeId}")
    public ResponseEntity<LeaveTypeResponse> updateLevel(
            @PathVariable UUID typeId,
            @Valid @RequestBody LeaveTypeRequest request
    ) {
        LeaveTypeResponse response = typeService.updateType(typeId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/workflow/hr/delete/leave/type/{typeId}")
    public ResponseEntity<Void> deleteType(
            @PathVariable UUID typeId
    ) {
        typeService.deleteType(typeId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/hr/leave/type/{typeId}")
    public ResponseEntity<LeaveTypeResponse> getType(
            @PathVariable UUID typeId
    ) {
        LeaveTypeResponse response = typeService.getType(typeId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/leave/types")
    public ResponseEntity<Page<LeaveTypeResponse>> getAllTypes(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<LeaveTypeResponse> responses = typeService.getAllTypes(pageable);
        return ResponseEntity.ok(responses);
    }
}
