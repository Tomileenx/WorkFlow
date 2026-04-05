package com.workflow.demo.jobRole;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record JobRoleRequest(
        @NotBlank(message = "JobRole cannot be blank")
        String jobRole,

        @NotNull(message = "DepartmentId cannot be null")
        UUID departmentId,

        @NotNull(message = "Unit Id cannot be null")
        UUID unitId
) {
}
