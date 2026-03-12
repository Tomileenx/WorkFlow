package com.workflow.demo.leaveApproval;

import com.workflow.demo.department.Department;
import com.workflow.demo.department.DepartmentRepo;
import com.workflow.demo.designation.Designation;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.level.Level;
import com.workflow.demo.level.LevelRepo;
import com.workflow.demo.role.Role;
import com.workflow.demo.role.RoleRepo;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class LeaveApprovalService {
    private final LeaveApprovalRepo leaveApprovalRepo;
    private final DepartmentRepo departmentRepo;
    private final RoleRepo roleRepo;
    private final LevelRepo levelRepo;
    private final LeaveApprovalMapper leaveApprovalMapper;

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public LeaveApprovalResponse createLeaveApproval(LeaveApprovalRequest request) {
        if (leaveApprovalRepo.existsByRole_IdAndDepartment_IdAndApprovalLevel_IdAndLevelName(
                request.roleId(),
                request.departmentId(),
                request.approvalLevelId(),
                request.levelName())
        ) {
            throw new AlreadyExists("Leave Approval already exists");
        }

        Role role = roleRepo.findById(request.roleId())
                .orElseThrow(() -> new NotFound(request.roleId() + " not found"));

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + " not found"));

        Level approvalLevel = levelRepo.findById(request.approvalLevelId())
                .orElseThrow(() -> new NotFound(request.approvalLevelId() + " not found"));

        LeaveApproval leaveApproval = leaveApprovalMapper.toEntity(request);
        leaveApproval.setRole(role);
        leaveApproval.setDepartment(department);
        leaveApproval.setApprovalLevel(approvalLevel);

        leaveApprovalRepo.save(leaveApproval);

        return leaveApprovalMapper.toResponse(leaveApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public LeaveApprovalResponse updateLeaveApproval(UUID id, LeaveApprovalRequest request) {
        LeaveApproval leaveApproval = leaveApprovalRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        if (leaveApprovalRepo.existsByRole_IdAndDepartment_IdAndApprovalLevel_IdAndLevelNameAndIdNot(
               request.roleId(),
               request.departmentId(),
               request.approvalLevelId(),
               request.levelName(),
               id)
        ) {
            throw new AlreadyExists("Leave Approval already exists");
        }

        Role role = roleRepo.findById(request.roleId())
                .orElseThrow(() -> new NotFound(request.roleId() + " not found"));

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + " not found"));

        Level approvalLevel = levelRepo.findById(request.approvalLevelId())
                .orElseThrow(() -> new NotFound(request.approvalLevelId() + " not found"));

        leaveApprovalMapper.updateEntityFromRequest(request, leaveApproval);
        leaveApproval.setRole(role);
        leaveApproval.setDepartment(department);
        leaveApproval.setApprovalLevel(approvalLevel);

        return leaveApprovalMapper.toResponse(leaveApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public void deleteLeaveApproval(UUID id) {
        LeaveApproval leaveApproval = leaveApprovalRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        leaveApprovalRepo.delete(leaveApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public LeaveApprovalResponse getLeaveApproval(UUID id) {
        LeaveApproval leaveApproval = leaveApprovalRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        return leaveApprovalMapper.toResponse(leaveApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public Page<LeaveApprovalResponse> getAllLeaveApprovals(Pageable pageable) {
        Page<LeaveApproval> page = leaveApprovalRepo.findAll(pageable);

        return page.map(leaveApprovalMapper::toResponse);
    }
}
