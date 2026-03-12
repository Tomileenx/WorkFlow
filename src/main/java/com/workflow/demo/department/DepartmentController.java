package com.workflow.demo.department;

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
public class DepartmentController {
    private final DepartmentService departmentService;

    @PostMapping("/workflow/admin/create/department")
    public ResponseEntity<DepartmentResponse> createDepartment(
            @Valid @RequestBody DepartmentRequest request
    ) {
        DepartmentResponse response = departmentService.createDepartment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/admin/update/department/{deptId}")
    public ResponseEntity<DepartmentResponse> updateDepartment(
            @PathVariable UUID deptId,
            @Valid @RequestBody DepartmentRequest request
    ) {
        DepartmentResponse response = departmentService.createDepartment(request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/workflow/admin/delete/department/{deptId}")
    public ResponseEntity<Void> deleteDepartment(
            @PathVariable UUID deptId
    ) {
        departmentService.deleteDepartment(deptId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/admin/department/{deptId}")
    public ResponseEntity<DepartmentResponse> getAllDepartment(
           @PathVariable UUID deptId
    ) {
        DepartmentResponse response = departmentService.getDepartment(deptId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/departments")
    public ResponseEntity<Page<DepartmentResponse>> getAllDepartments(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<DepartmentResponse> departmentResponses =
                departmentService.getAllDepartments(pageable);

        return ResponseEntity.ok(departmentResponses);
    }
}
