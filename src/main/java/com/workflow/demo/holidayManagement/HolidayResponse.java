package com.workflow.demo.holidayManagement;

import java.time.LocalDate;
import java.util.UUID;

public record HolidayResponse(
        UUID id,
        String holidayTitle,
        LocalDate startDate,
        LocalDate endDate,
        boolean recurring
) {
}
