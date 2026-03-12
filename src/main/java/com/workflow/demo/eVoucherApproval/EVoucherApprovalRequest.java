package com.workflow.demo.eVoucherApproval;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Set;
import java.util.UUID;

public record EVoucherApprovalRequest(
        @NotNull(message = "Department Id cannot be null")
        UUID departmentId,

        @NotNull(message = "Level cannot be null")
        UUID levelId,

        @NotEmpty(message = "Approving officer Id cannot be null")
        Set<UUID> approvalOfficerIds
) {
}
