package com.workflow.demo.exitApproval;

import com.workflow.demo.user.DesignationSummaryResponse;

import java.util.UUID;

public record ExitResponse(
        UUID id,
        DesignationSummaryResponse designation,
        int approvalLevel,
        String approvingDesignation
) {
}
