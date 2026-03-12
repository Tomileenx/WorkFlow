package com.workflow.demo.leaveApproval;

import java.util.UUID;

public record RoleSummaryResponse(
        UUID id,
        String name
) {
}
