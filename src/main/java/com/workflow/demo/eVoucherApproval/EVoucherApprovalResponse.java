package com.workflow.demo.eVoucherApproval;

import com.workflow.demo.department.UserSummaryResponse;
import com.workflow.demo.designation.DepartmentSummaryResponse;
import com.workflow.demo.leaveApproval.LevelSummaryResponse;

import java.util.List;
import java.util.UUID;

public record EVoucherApprovalResponse(
        UUID id,

        DepartmentSummaryResponse department,

        LevelSummaryResponse level,

        List<UserSummaryResponse> approvalOfficers
) {
}
