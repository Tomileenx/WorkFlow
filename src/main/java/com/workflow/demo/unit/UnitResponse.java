package com.workflow.demo.unit;

import com.workflow.demo.department.UserSummaryResponse;
import com.workflow.demo.designation.DepartmentSummaryResponse;

import java.util.UUID;

public record UnitResponse(
        UUID id,
        String name,
        String code,
        DepartmentSummaryResponse department,
        UserSummaryResponse unitLead
) {
}
