package com.workflow.demo.staffExitApproval;

import com.workflow.demo.designation.Designation;
import com.workflow.demo.user.DesignationSummaryResponse;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record StaffExitResponse(
        UUID id,
        DesignationSummaryResponse designation,
        int approvalLevel,
        String hod
) {
}
