package com.workflow.demo.designation;

import java.util.UUID;

public record DepartmentSummaryResponse(
        UUID id,
        String name,
        String code
) {
}
