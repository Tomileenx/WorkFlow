package com.workflow.demo.eMemoApproval;

import com.workflow.demo.department.UserSummaryResponse;
import com.workflow.demo.enumFolder.EmemoType;
import com.workflow.demo.leaveApproval.LevelSummaryResponse;

public record EmemoApprovalResponse(
        LevelSummaryResponse level,
        EmemoType ememoType,
        String officerType,
        UserSummaryResponse officer
) {
}

