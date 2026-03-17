package com.workflow.demo.unit;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record UnitRequest(
        @NotBlank(message = "Name cannot be blank")
        String name,

        String code,

        @NotNull(message = "Department Id cannot be null")
        UUID departmentId,

        @NotNull(message = "Department Id cannot be null")
        UUID unitLeadId
) {
}
