package com.workflow.demo.candidateOffer;

import com.workflow.demo.designation.DepartmentSummaryResponse;
import com.workflow.demo.enumFolder.CandidateStatus;
import com.workflow.demo.leaveApproval.LevelSummaryResponse;
import com.workflow.demo.unit.UnitSummaryResponse;

import java.time.LocalDate;
import java.util.UUID;

public record CandidateOfferResponse(
        UUID id,
        String candidateName,
        DepartmentSummaryResponse department,
        UnitSummaryResponse unit,
        LevelSummaryResponse level,
        LocalDate proposedStartDate,
        LocalDate newStartDate,
        CandidateStatus status
) {
}
