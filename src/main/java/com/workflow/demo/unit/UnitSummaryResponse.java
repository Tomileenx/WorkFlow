package com.workflow.demo.unit;

import java.util.UUID;

public record UnitSummaryResponse(
        UUID id,
        String name
) {
}
