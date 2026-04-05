package com.workflow.demo.holidayManagement;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public record HolidayRequest(
        String holidayTitle,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MM-dd-yyyy")
        LocalDate startDate,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MM-dd-yyyy")
        LocalDate endDate,
        boolean recurring
) {
}
