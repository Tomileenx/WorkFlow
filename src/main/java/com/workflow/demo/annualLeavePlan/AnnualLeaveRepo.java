package com.workflow.demo.annualLeavePlan;

import com.workflow.demo.holidayManagement.HolidayManagement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AnnualLeaveRepo extends JpaRepository<AnnualLeavePlan, UUID> {
    boolean existsByPeriodTitle(String periodTitle);
}
