package com.workflow.demo.leaveType;

import java.util.UUID;

public record LeaveTypeResponse(
        UUID id,
        String name,
        String description,
        int maxLeaveDays
) {
}
