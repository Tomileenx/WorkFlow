package com.workflow.demo.annualLeavePlan;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record AnnualLeaveRequest(
        @NotBlank(message = "Period title cannot be blank")
        String periodTitle,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
        LocalDate startDate,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
        LocalDate endDate
) {
}
