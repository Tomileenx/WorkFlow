package com.workflow.demo.leaveApproval;

import java.util.UUID;

public record LevelSummaryResponse(
        UUID id,
        Integer level
) {
}
