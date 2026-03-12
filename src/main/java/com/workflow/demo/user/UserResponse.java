package com.workflow.demo.user;

import com.workflow.demo.enumFolder.AccountStatus;
import com.workflow.demo.enumFolder.EmploymentType;
import com.workflow.demo.enumFolder.GenderType;
import com.workflow.demo.leaveApproval.RoleSummaryResponse;

import java.util.Set;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        Set<RoleSummaryResponse> roles,
        GenderType gender,
        String subsidiary,
        DesignationSummaryResponse designation,
        EmploymentType employmentType,
        AccountStatus accountStatus
) {
}
