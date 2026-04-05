package com.workflow.demo.leaveType;

import java.util.UUID;

public record LeaveTypeSummary(
        UUID id,
        String name
) {
}
