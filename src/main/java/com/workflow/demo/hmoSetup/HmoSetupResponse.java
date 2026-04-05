package com.workflow.demo.hmoSetup;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.workflow.demo.department.UserSummaryResponse;
import com.workflow.demo.hmo.HmoSummaryResponse;

import java.time.LocalDate;
import java.util.UUID;

public record HmoSetupResponse(
        UUID id,
        UserSummaryResponse user,
        HmoSummaryResponse hmo,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MM-dd-yyyy")
        LocalDate registrationDate
) {
}
