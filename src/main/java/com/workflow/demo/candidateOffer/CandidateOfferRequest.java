package com.workflow.demo.candidateOffer;

import com.workflow.demo.enumFolder.CandidateStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record CandidateOfferRequest(
        @NotBlank(message = "Candidate Name cannot be blank")
        String candidateName,

        @NotNull(message = "DepartmentId cannot be null")
        UUID departmentId,

        @NotNull(message = "Unit Id cannot be null")
        UUID unitId,

        @NotNull(message = "Level Id cannot be null")
        UUID levelId,

        @NotNull(message = "Proposed Start Date cannot be null")
        LocalDate proposedStartDate,

        @NotNull(message = "New Start Date cannot be null")
        LocalDate newStartDate,

        CandidateStatus status
) {
}
