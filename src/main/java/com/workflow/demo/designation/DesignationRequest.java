package com.workflow.demo.designation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record DesignationRequest(
        @NotBlank(message = "Name cannot be blank")
        String name,

        @NotBlank(message = "Code cannot be blank")
        String code,

        @NotNull(message = "Department cannot be blank")
        UUID departmentId
) {
}
