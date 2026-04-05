package com.workflow.demo.designation;

import com.workflow.demo.department.*;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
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
public class DesignationService {
    private final DesignationRepo designationRepo;
    private final DesignationMapper designationMapper;
    private final DepartmentRepo departmentRepo;

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public DesignationResponse createDesignation(DesignationRequest request) {
        if (designationRepo.existsByNameIgnoreCase(request.name())) {
            throw new AlreadyExists(request.name() + " already exists");
        }

        Department dept = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + "not found"));

        Designation designation = designationMapper.toEntity(request);
        designation.setDepartment(dept);
        designation.setCreatedAt(Instant.now());

        designationRepo.save(designation);

        return designationMapper.toResponse(designation);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public DesignationResponse updateDesignation(UUID designId, DesignationRequest request) {
        Designation designation = designationRepo.findById(designId)
                .orElseThrow(() -> new NotFound(designId + " not found"));

        if (!designation.getName().equals(request.name())
                && designationRepo.existsByNameIgnoreCase(request.name())) {
            throw new AlreadyExists("Designation already assigned");
        }

        Department dept = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + "not found"));


        designationMapper.updateEntityFromRequest(request, designation);

        designation.setDepartment(dept);
        designation.setUpdatedAt(Instant.now());

        return designationMapper.toResponse(designation);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public void deleteDesignation(UUID designId) {
        Designation design = designationRepo.findById(designId)
                .orElseThrow(() -> new NotFound(designId + " not found"));

        designationRepo.delete(design);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public DesignationResponse getDesignation(UUID designId) {
        Designation design = designationRepo.findById(designId)
                .orElseThrow(() -> new NotFound(designId + " not found"));

        return designationMapper.toResponse(design);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<DesignationResponse> getAllDesignations(Pageable pageable) {
        Page<Designation> page = designationRepo.findAll(pageable);

        return page.map(designationMapper::toResponse);
    }
}
