package com.workflow.demo.jobRole;

import com.workflow.demo.candidateOffer.*;
import com.workflow.demo.department.Department;
import com.workflow.demo.department.DepartmentRepo;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.unit.Unit;
import com.workflow.demo.unit.UnitRepo;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@AllArgsConstructor
public class JobRoleService {
    private final JobRoleRepo jobRoleRepo;
    private final JobRoleMapper jobRoleMapper;
    private final DepartmentRepo departmentRepo;
    private final UnitRepo unitRepo;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public JobRoleResponse createJobRole(JobRoleRequest request) {
        if (jobRoleRepo.existsByJobRole(request.jobRole())) {
            throw new AlreadyExists(request.jobRole() + " already exists");
        }

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + " not found"));

        Unit unit = unitRepo.findById(request.unitId())
                .orElseThrow(() -> new NotFound(request.unitId() + " not found"));

        JobRole jobRole = jobRoleMapper.toEntity(request);
        jobRole.setDepartment(department);
        jobRole.setUnit(unit);

        jobRoleRepo.save(jobRole);

        return jobRoleMapper.toResponse(jobRole);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public JobRoleResponse updateJobRole(UUID id, JobRoleRequest request) {
        JobRole jobRole = jobRoleRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        Department department = departmentRepo.findById(request.departmentId())
                .orElseThrow(() -> new NotFound(request.departmentId() + " not found"));

        Unit unit = unitRepo.findById(request.unitId())
                .orElseThrow(() -> new NotFound(request.unitId() + " not found"));

        jobRoleMapper.updateEntityFromRequest(request, jobRole);
        jobRole.setDepartment(department);
        jobRole.setUnit(unit);

        jobRoleRepo.save(jobRole);

        return jobRoleMapper.toResponse(jobRole);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public JobRoleResponse getJobRole(UUID id) {
        JobRole jobRole = jobRoleRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        return jobRoleMapper.toResponse(jobRole);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<JobRoleResponse> getJobRoles(Pageable pageable) {
        Page<JobRole> page = jobRoleRepo.findAll(pageable);

        return page.map(jobRoleMapper::toResponse);
    }

    @Transactional
    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    public void deleteJobRole(UUID id) {
        JobRole jobRole = jobRoleRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        jobRoleRepo.delete(jobRole);
    }
}
