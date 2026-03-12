package com.workflow.demo.department;

import java.util.UUID;

public record DepartmentResponse(
        UUID id,
        String name,
        String code,
        UserSummaryResponse hod
) {
}
