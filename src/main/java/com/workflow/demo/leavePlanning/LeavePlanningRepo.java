package com.workflow.demo.leavePlanning;

import com.workflow.demo.annualLeavePlan.AnnualLeavePlan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LeavePlanningRepo extends JpaRepository<LeavePlanning, UUID> {
    Optional<LeavePlanning> findByIdAndUser_Id(UUID planningId, UUID userId);

    boolean existsByUser_IdAndLeaveType_IdAndDate(UUID userId, UUID leaveTypeId, LocalDate date);

    boolean existsByUser_IdAndLeaveType_IdAndDateAndIdNot(
            UUID userId,
            UUID leaveTypeId,
            LocalDate date,
            UUID planningId
    );

    Page<LeavePlanning> findAllByUser_Id(Pageable pageable, UUID userId);
}
