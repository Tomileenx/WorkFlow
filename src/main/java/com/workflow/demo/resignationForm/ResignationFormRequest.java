package com.workflow.demo.resignationForm;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public record ResignationFormRequest(
        String alternativeEmailAddress,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MM-dd-yyyy")
        LocalDate disengagementDate,
        String reasonForResignation
) {
}
