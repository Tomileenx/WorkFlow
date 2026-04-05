package com.workflow.demo.exitApproval;

import com.workflow.demo.staffExitApproval.StaffExitApproval;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ExitRepo extends JpaRepository<ExitApproval, UUID> {
      boolean existsByDesignation_IdAndApprovalLevelAndApprovingDesignation(
              UUID designationId,
              int approvalLevel,
              String approvingDesignation
      );

      boolean existsByDesignation_IdAndApprovalLevelAndApprovingDesignationAndIdNot(
              UUID designationId,
              int approvalLevel,
              String approvingDesignation,
              UUID id
      );
}
