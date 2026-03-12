package com.workflow.demo.eVoucherApproval;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EVoucherApprovalRepo extends JpaRepository<EVoucherApproval, UUID> {
    boolean existsByDepartment_IdAndLevel_Id(UUID departmentId, UUID levelId);

    boolean existsByDepartment_IdAndLevel_IdAndIdNot(
            UUID departmentId,
            UUID levelId,
            UUID eVoucherId
    );
}
