package com.workflow.demo.unit;

import com.workflow.demo.department.Department;
import com.workflow.demo.department.DepartmentRepo;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.user.User;
import com.workflow.demo.user.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@AllArgsConstructor
public class UnitService {
    private final UnitRepo unitRepo;
    private final UnitMapper unitMapper;
    private final DepartmentRepo departmentRepo;
    private final UserRepo userRepo;

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public UnitResponse createUnit(UnitRequest request) {
        if (unitRepo.existsByNameIgnoreCase(request.name())) {
            throw new AlreadyExists(request.name() + " already exists");
        }

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + " not found"));

        User unitLead = userRepo.findById(request.unitLeadId())
                .orElseThrow(() -> new NotFound(request.unitLeadId() + " not found"));

        Unit unit = unitMapper.toEntity(request);
        unit.setDepartment(department);
        unit.setUnitLead(unitLead);

        unitRepo.save(unit);

        return unitMapper.toResponse(unit);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public UnitResponse updateUnit(UUID unitId, UnitRequest request) {
        Unit unit = unitRepo.findById(unitId)
                .orElseThrow(() -> new NotFound(unitId + " not found"));

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + " not found"));

        User unitLead = userRepo.findById(request.unitLeadId())
                .orElseThrow(() -> new NotFound(request.unitLeadId() + " not found"));

        unitMapper.updateEntityFromRequest(request, unit);
        unit.setDepartment(department);
        unit.setUnitLead(unitLead);

        return unitMapper.toResponse(unit);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public UnitResponse getUnit(UUID unitId) {
        Unit unit = unitRepo.findById(unitId)
                .orElseThrow(() -> new NotFound(unitId + " not found"));

        return unitMapper.toResponse(unit);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<UnitResponse> getAllUnits(Pageable pageable) {
        Page<Unit> page = unitRepo.findAll(pageable);

        return page.map(unitMapper::toResponse);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public void deleteUnit(UUID unitId) {
        Unit unit = unitRepo.findById(unitId)
                .orElseThrow(() -> new NotFound(unitId + " not found"));

        unitRepo.delete(unit);
    }
}
