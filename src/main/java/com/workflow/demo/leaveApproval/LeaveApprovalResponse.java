package com.workflow.demo.leaveApproval;

import com.workflow.demo.designation.DepartmentSummaryResponse;

import java.util.UUID;

public record LeaveApprovalResponse(
        UUID id,
        RoleSummaryResponse role,
        String levelName,
        Long levelOrder,
        DepartmentSummaryResponse department,
        LevelSummaryResponse approvalLevel,
        String description
) {
}
