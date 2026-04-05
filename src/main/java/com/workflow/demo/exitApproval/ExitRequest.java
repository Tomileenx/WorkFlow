package com.workflow.demo.exitApproval;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ExitRequest(
        @NotNull(message = "Designation id cannot be null")
        UUID designationId,

        @NotNull(message = "Approval level cannot be blank")
        int approvalLevel,

        @NotBlank(message = "Approving Designation cannot be blank")
        String approvingDesignation
) {
}
