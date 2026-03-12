package com.workflow.demo.level;

import java.util.UUID;

public record LevelResponse(
        UUID id,
        Integer level,
        String code,
        Long basicSalary,
        Integer annualLeaveDays,
        Long transportAllowance,
        Integer totalLeaveDays,
        Integer minimumLeaveDays,
        Long domesticAllowance,
        Long utilityAllowance,
        Integer leaveExpirationInterval,
        Integer lunchSubsidy
) {
}
