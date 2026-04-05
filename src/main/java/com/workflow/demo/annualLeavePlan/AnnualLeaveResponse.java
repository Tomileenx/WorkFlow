package com.workflow.demo.annualLeavePlan;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import jdk.jfr.Name;

import java.time.LocalDate;
import java.util.UUID;

public record AnnualLeaveResponse(
        UUID id,
        String periodTitle,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
        LocalDate startDate,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MMM-dd-yyyy")
        LocalDate endDate
) {
}
