package com.workflow.demo.leaveApproval;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record LeaveApprovalRequest(
    @NotNull(message = "Role Id cannot be null")
    UUID roleId,

    @NotBlank(message = "Level name cannot be blank")
    String levelName,

    @NotNull(message = "Level order cannot be null")
    Long levelOrder,

    @NotNull(message = "Department Id cannot be null")
    UUID departmentId,

    @NotNull(message = "Approval level cannot be blank")
    UUID approvalLevelId,

    String description
) {
}
