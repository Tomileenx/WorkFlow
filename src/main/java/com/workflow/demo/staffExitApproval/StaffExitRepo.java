package com.workflow.demo.staffExitApproval;

import com.workflow.demo.role.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface StaffExitRepo extends JpaRepository<StaffExitApproval, UUID> {
      boolean existsByDesignation_IdAndApprovalLevelAndHod(
              UUID designationId,
              int approvalLevel,
              String hod
      );

      boolean existsByDesignation_IdAndApprovalLevelAndHodAndIdNot(
              UUID designationId,
              int approvalLevel,
              String hod,
              UUID id
      );
}
