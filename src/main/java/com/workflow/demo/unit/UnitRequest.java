package com.workflow.demo.unit;

import java.util.UUID;

public record UnitRequest(
        String name,
        String code,
        UUID departmentId,
        UUID unitLeadId
) {
}
