package com.workflow.demo.jobRole;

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
public class JobRoleController {
    private final JobRoleService jobRoleService;

    @PostMapping("/workflow/hr/create/job/role")
    public ResponseEntity<JobRoleResponse> createJobRole(
            @Valid @RequestBody JobRoleRequest request
    ) {
        JobRoleResponse response = jobRoleService.createJobRole(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/hr/update/job/role/{id}")
    public ResponseEntity<JobRoleResponse> updateJobRole(
            @PathVariable UUID id,
            @Valid @RequestBody JobRoleRequest request
    ) {
        JobRoleResponse response = jobRoleService.updateJobRole(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/job/role/{id}")
    public ResponseEntity<JobRoleResponse> getJobRole(
            @PathVariable UUID id
    ) {
        JobRoleResponse response = jobRoleService.getJobRole(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/job/roles")
    public ResponseEntity<Page<JobRoleResponse>> getAllOffers(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<JobRoleResponse> responses =
                jobRoleService.getJobRoles(pageable);

        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/workflow/hr/delete/job/role/{id}")
    public ResponseEntity<Void> deleteJobRole(
            @PathVariable UUID id
    ) {
        jobRoleService.deleteJobRole(id);
        return ResponseEntity.noContent().build();
    }
}
