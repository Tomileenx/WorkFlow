package com.workflow.demo.leaveApproval;

import com.workflow.demo.enumFolder.EmemoType;
import com.workflow.demo.role.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LeaveApprovalRepo extends JpaRepository<LeaveApproval, UUID> {
    boolean existsByRole_IdAndDepartment_IdAndApprovalLevel_IdAndLevelName(
            UUID roleId,
            UUID departmentId,
            UUID approvalLevelId,
            String levelName
    );

    boolean existsByRole_IdAndDepartment_IdAndApprovalLevel_IdAndLevelNameAndIdNot(
            UUID roleId,
            UUID departmentId,
            UUID approvalLevelId,
            String levelName,
            UUID id
    );
}
