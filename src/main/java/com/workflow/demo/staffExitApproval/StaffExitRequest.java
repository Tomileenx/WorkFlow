package com.workflow.demo.staffExitApproval;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record StaffExitRequest(
        @NotNull(message = "Designation id cannot be null")
        UUID designationId,

        @NotNull(message = "Approval level cannot be blank")
        int approvalLevel,

        @NotBlank(message = "Department cannot be blank")
        String hod
) {
}
