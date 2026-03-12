package com.workflow.demo.level;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LevelRequest(
        @NotNull(message = "Name cannot be blank")
        Integer level,

        @NotBlank(message = "Code cannot be blank")
        String code,

        @NotNull(message = "Basic salary cannot be null")
        Long basicSalary,

        @NotNull(message = "Annual leave days cannot be null")
        Integer annualLeaveDays,

        @NotNull(message = "Transport allowance cannot be null")
        Long transportAllowance,

        @NotNull(message = "Total leave days cannot be null")
        Integer totalLeaveDays,

        @NotNull(message = "Minimum leave cannot be null")
        Integer minimumLeaveDays,

        @NotNull(message = "Domestic allowance cannot be null")
        Long domesticAllowance,

        @NotNull(message = "Utility allowance cannot be null")
        Long utilityAllowance,

        @NotNull(message = "Leave expiration interval cannot be null")
        Integer leaveExpirationInterval,

        Integer lunchSubsidy
) {
}
