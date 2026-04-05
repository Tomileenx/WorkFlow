package com.workflow.demo.candidateOffer;

import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CandidateOfferUpdateRequest(
        @NotNull(message = "New Start Date cannot be null")
        LocalDate newStartDate,

        @Email
        String officialEmail,

        String comment
) {
}
