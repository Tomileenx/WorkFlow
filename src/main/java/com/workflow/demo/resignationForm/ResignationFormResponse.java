package com.workflow.demo.resignationForm;

import java.time.LocalDate;
import java.util.UUID;

public record ResignationFormResponse(
        UUID id,
        String alternativeEmailAddress,
        LocalDate disengagementDate,
        String reasonForResignation,
        String resignationLetterPath,
        String originalFileName
) {
}
