package com.workflow.demo.jobRole;

import com.workflow.demo.designation.DepartmentSummaryResponse;
import com.workflow.demo.unit.UnitSummaryResponse;

import java.util.UUID;

public record JobRoleResponse(
        UUID id,
        String jobRole,
        DepartmentSummaryResponse department,
        UnitSummaryResponse unit
) {
}
