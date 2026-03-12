package com.workflow.demo.department;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record DepartmentRequest(
        @NotBlank(message = "Name cannot be blank")
        String name,

        @NotBlank(message = "Code cannot be blank")
        String code,

        @NotNull(message = "Hod user id cannot be blank")
        UUID hodUserId
) {
}
