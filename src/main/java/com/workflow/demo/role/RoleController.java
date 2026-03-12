package com.workflow.demo.role;

import com.workflow.demo.level.LevelRequest;
import com.workflow.demo.level.LevelResponse;
import com.workflow.demo.level.LevelService;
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
public class RoleController {
    private final RoleService roleService;

    @PostMapping("/workflow/admin/create/role")
    public ResponseEntity<RoleResponse> createRole(
            @Valid @RequestBody RoleRequest request
    ) {
        RoleResponse response = roleService.createRole(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/admin/update/role/{roleId}")
    public ResponseEntity<RoleResponse> updateLeave(
            @PathVariable UUID roleId,
            @Valid @RequestBody RoleRequest request
    ) {
        RoleResponse response = roleService.updateRole(roleId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/workflow/admin/delete/role/{roleId}")
    public ResponseEntity<Void> deleteRole(
            @PathVariable UUID roleId
    ) {
        roleService.deleteRole(roleId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/admin/role/{roleId}")
    public ResponseEntity<RoleResponse> getRole(
           @PathVariable UUID roleId
    ) {
        RoleResponse response = roleService.getRole(roleId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/roles")
    public ResponseEntity<Page<RoleResponse>> getAllRoles(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<RoleResponse> roleResponses = roleService.getAllRoles(pageable);
        return ResponseEntity.ok(roleResponses);
    }
}
