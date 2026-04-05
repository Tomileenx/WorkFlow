package com.workflow.demo.staffExitApproval;

import com.workflow.demo.designation.Designation;
import com.workflow.demo.designation.DesignationRepo;
import com.workflow.demo.eMemoApproval.*;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.level.Level;
import com.workflow.demo.level.LevelRepo;
import com.workflow.demo.user.User;
import com.workflow.demo.user.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@AllArgsConstructor
public class StaffExitService {
    private final StaffExitRepo staffExitRepo;
    private final DesignationRepo designRepo;
    private final StaffExitMapper staffExitMapper;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public StaffExitResponse createStaffExit(StaffExitRequest request) {
        if (staffExitRepo.existsByDesignation_IdAndApprovalLevelAndHod(
                request.designationId(),
                request.approvalLevel(),
                request.hod())
        )
        {
            throw new AlreadyExists(
                    "Staff exit approval already exists"
            );
        }

        Designation design = designRepo.findById(request.designationId())
                .orElseThrow(() -> new NotFound(request.designationId() + " not found"));

        StaffExitApproval staffExit = staffExitMapper.toEntity(request);
        staffExit.setDesignation(design);

        staffExitRepo.save(staffExit);

        return staffExitMapper.toResponse(staffExit);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public StaffExitResponse updateStaffExit(UUID id, StaffExitRequest request) {
        StaffExitApproval staffExit = staffExitRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        if (staffExitRepo.existsByDesignation_IdAndApprovalLevelAndHodAndIdNot(
                request.designationId(),
                request.approvalLevel(),
                request.hod(),
                id
        )) {
            throw new AlreadyExists("Staff exit approval already exists");
        }

        Designation design = designRepo.findById(request.designationId())
                .orElseThrow(() -> new NotFound(request.designationId() + " not found"));

        staffExitMapper.updateEntityFromRequest(request, staffExit);
        staffExit.setDesignation(design);

        staffExitRepo.save(staffExit);

        return staffExitMapper.toResponse(staffExit);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public void deleteStaffExit(UUID id) {
        StaffExitApproval staffExit = staffExitRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        staffExitRepo.delete(staffExit);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public StaffExitResponse getStaffExit(UUID id) {
        StaffExitApproval staffExit = staffExitRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

       return staffExitMapper.toResponse(staffExit);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<StaffExitResponse> getAllStaffExit(Pageable pageable) {
        if (pageable.getPageSize() > 20) {
            pageable = PageRequest.of(pageable.getPageNumber(), 20, pageable.getSort());
        }

        Page<StaffExitApproval> page = staffExitRepo.findAll(pageable);

        return page.map(staffExitMapper::toResponse);
    }
}
