package com.workflow.demo.designation;

import java.util.UUID;

public record DesignationResponse(
        UUID id,
        String name,
        String code,
        DepartmentSummaryResponse department
) {
}
