package com.workflow.demo.eVoucherApproval;

import com.workflow.demo.department.Department;
import com.workflow.demo.department.DepartmentRepo;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.level.Level;
import com.workflow.demo.level.LevelRepo;
import com.workflow.demo.user.User;
import com.workflow.demo.user.UserRepo;
import com.workflow.demo.user.UserResponse;
import lombok.AllArgsConstructor;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
@AllArgsConstructor
public class EVoucherApprovalService {
    private final EVoucherApprovalRepo eVoucherApprovalRepo;
    private final DepartmentRepo departmentRepo;
    private final UserRepo userRepo;
    private final EVoucherApprovalMapper eVoucherApprovalMapper;
    private final LevelRepo levelRepo;

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public EVoucherApprovalResponse createEVoucherApproval(EVoucherApprovalRequest request) {
        if (eVoucherApprovalRepo.existsByDepartment_IdAndLevel_Id(
                request.departmentId(),
                request.levelId()
        )) {
            throw new AlreadyExists("E-Voucher approval already exists");
        }

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound("Department not found"));

        Level level = levelRepo.findById(request.levelId())
                .orElseThrow(() -> new NotFound(request.levelId() + " not found"));

        int requiredCount = Math.min(level.getLevel(), 3);

        if (request.approvalOfficerIds().size() != requiredCount) {
            throw new IllegalArgumentException(
                    "Level " + level.getLevel() + " requires exactly "
                    + requiredCount + " approving officers"
            );
        }

        Set<User> approvalOfficers = new HashSet<>(userRepo.findAllById(request.approvalOfficerIds()));

        if (approvalOfficers.size() != request.approvalOfficerIds().size()) {
            throw new NotFound("One or more approval officers not found");
        }

        EVoucherApproval eVoucherApproval = eVoucherApprovalMapper.toEntity(request);
        eVoucherApproval.setDepartment(department);
        eVoucherApproval.setApprovalOfficers(approvalOfficers);
        eVoucherApproval.setLevel(level);

        eVoucherApprovalRepo.save(eVoucherApproval);

        return eVoucherApprovalMapper.toResponse(eVoucherApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public EVoucherApprovalResponse updateEVoucherApproval(UUID eVoucherId, EVoucherApprovalRequest request) {
        EVoucherApproval eVoucherApproval = eVoucherApprovalRepo.findById(eVoucherId)
                .orElseThrow(() -> new NotFound(eVoucherId + " not found"));

        if (eVoucherApprovalRepo.existsByDepartment_IdAndLevel_IdAndIdNot(
               request.departmentId(),
                request.levelId(),
                eVoucherId
        )) {
            throw new AlreadyExists("E-Voucher approval already exists");
        }

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound("Department not found"));

        Level level = levelRepo.findById(request.levelId())
                .orElseThrow(() -> new NotFound(request.levelId() + " not found"));

        int requiredCount = Math.min(level.getLevel(), 3);

        if (request.approvalOfficerIds().size() != requiredCount) {
            throw new IllegalArgumentException(
                    "Level " + level.getLevel() + " requires exactly "
                            + requiredCount + " approving officers"
            );
        }

        Set<User> approvalOfficers = new HashSet<>(userRepo.findAllById(request.approvalOfficerIds()));

        if (approvalOfficers.size() != request.approvalOfficerIds().size()) {
            throw new NotFound("One or more approval officers not found");
        }

        eVoucherApprovalMapper.updateEntityFromRequest(request, eVoucherApproval);
        eVoucherApproval.setDepartment(department);
        eVoucherApproval.setApprovalOfficers(approvalOfficers);
        eVoucherApproval.setLevel(level);

        return eVoucherApprovalMapper.toResponse(eVoucherApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public void deleteEVoucherApproval(UUID eVoucherId) {
        EVoucherApproval eVoucherApproval = eVoucherApprovalRepo.findById(eVoucherId)
                .orElseThrow(() -> new NotFound(eVoucherId + " not found"));

        eVoucherApprovalRepo.delete(eVoucherApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public EVoucherApprovalResponse getEVoucherApproval(UUID eVoucherId) {
        EVoucherApproval eVoucherApproval = eVoucherApprovalRepo.findById(eVoucherId)
                .orElseThrow(() -> new NotFound(eVoucherId + " not found"));

        return eVoucherApprovalMapper.toResponse(eVoucherApproval);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public Page<EVoucherApprovalResponse> getAllEVoucherApproval(Pageable pageable) {
        Page<EVoucherApproval> page = eVoucherApprovalRepo.findAll(pageable);

        return page.map(eVoucherApprovalMapper::toResponse);
    }
}
