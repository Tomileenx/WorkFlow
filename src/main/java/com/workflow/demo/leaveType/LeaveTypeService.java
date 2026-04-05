package com.workflow.demo.leaveType;

import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.level.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@AllArgsConstructor
public class LeaveTypeService {
    private final LeaveTypeRepo leaveTypeRepo;
    private final LeaveTypeMapper leaveTypeMapper;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public LeaveTypeResponse createType(LeaveTypeRequest request) {
        if (leaveTypeRepo.existsByName(request.name())) {
            throw new AlreadyExists(request.name() + " already exists");
        }

        LeaveType type = leaveTypeMapper.toEntity(request);
        leaveTypeRepo.save(type);

        return leaveTypeMapper.toResponse(type);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public LeaveTypeResponse updateType(UUID typeId, LeaveTypeRequest request) {
        LeaveType type = leaveTypeRepo.findById(typeId)
                .orElseThrow(() -> new NotFound(typeId + " not found"));

        if (!type.getName().equals(request.name())
                && leaveTypeRepo.existsByName(request.name())) {
            throw new AlreadyExists("Leave type already created");
        }

        leaveTypeMapper.updateEntityFromRequest(request, type);

        return leaveTypeMapper.toResponse(type);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public void deleteType(UUID typeId) {
        LeaveType type = leaveTypeRepo.findById(typeId)
                .orElseThrow(() -> new NotFound(typeId + " not found"));

        leaveTypeRepo.delete(type);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public LeaveTypeResponse getType(UUID typeId) {
        LeaveType type = leaveTypeRepo.findById(typeId)
                .orElseThrow(() -> new NotFound(typeId + " not found"));

        return leaveTypeMapper.toResponse(type);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<LeaveTypeResponse> getAllTypes(Pageable pageable) {
        Page<LeaveType> page = leaveTypeRepo.findAll(pageable);

        return page.map(leaveTypeMapper::toResponse);
    }
}
