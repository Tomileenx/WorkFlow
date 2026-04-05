package com.workflow.demo.holidayManagement;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface HolidayRepo extends JpaRepository<HolidayManagement, UUID> {
    boolean existsByHolidayTitle(String holidayTitle);
}
