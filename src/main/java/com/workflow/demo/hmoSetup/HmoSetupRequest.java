package com.workflow.demo.hmoSetup;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.util.UUID;

public record HmoSetupRequest(
        UUID userId,
        UUID hmoId,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MM-dd-yyyy")
        LocalDate registrationDate
) {
}
