package com.workflow.demo.leavePlanning;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.workflow.demo.leaveType.LeaveTypeSummary;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record LeavePlanningResponse(
        UUID id,
        LeaveTypeSummary leaveType,
        int noOfDays,
        String comments,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MM-dd-yyyy")
        LocalDate date,
        String contactAddressOnLeave,
        boolean collectLeaveAllowance

) {
}
