package com.workflow.demo.designation;

import com.workflow.demo.department.DepartmentRequest;
import com.workflow.demo.department.DepartmentResponse;
import com.workflow.demo.department.DepartmentService;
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
public class DesignationController {
    private final DesignationService designationService;

    @PostMapping("/workflow/admin/create/designation")
    public ResponseEntity<DesignationResponse> createDesignation(
            @Valid @RequestBody DesignationRequest request
    ) {
        DesignationResponse response = designationService.createDesignation(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/admin/update/designation/{designId}")
    public ResponseEntity<DesignationResponse> updateDesignation(
            @PathVariable UUID designId,
            @Valid @RequestBody DesignationRequest request
    ) {
        DesignationResponse response = designationService.updateDesignation(designId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/workflow/admin/delete/designation/{designId}")
    public ResponseEntity<Void> deleteDesignation(
            @PathVariable UUID designId
    ) {
        designationService.deleteDesignation(designId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/admin/designation/{designId}")
    public ResponseEntity<DesignationResponse> getDesignation(
            @PathVariable UUID designId
    ) {
        DesignationResponse response = designationService.getDesignation(designId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/designations")
    public ResponseEntity<Page<DesignationResponse>> getAllDesignations(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<DesignationResponse> designationResponses =
                designationService.getAllDesignations(pageable);

        return ResponseEntity.ok(designationResponses);
    }
}
