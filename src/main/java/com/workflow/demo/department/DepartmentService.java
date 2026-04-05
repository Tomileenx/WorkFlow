package com.workflow.demo.department;

import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.user.User;
import com.workflow.demo.user.UserRepo;
import lombok.AllArgsConstructor;
import org.aspectj.weaver.ast.Not;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@AllArgsConstructor
public class DepartmentService {
    private final DepartmentRepo departmentRepo;
    private final UserRepo userRepo;
    private final DepartmentMapper departmentMapper;

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public DepartmentResponse createDepartment(DepartmentRequest request) {
        if (departmentRepo.existsByNameIgnoreCase(request.name())) {
            throw new AlreadyExists(request.name() + " already exists");
        }

        User user = userRepo.findById(request.hodUserId())
                .orElseThrow(() -> new NotFound(request.hodUserId() + " not found"));

        Department dept = departmentMapper.toEntity(request);
        dept.setHod(user);
        dept.setCreatedAt(Instant.now());

        departmentRepo.save(dept);

        return departmentMapper.toResponse(dept);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public DepartmentResponse updateDepartment(UUID deptId, DepartmentRequest request) {
        Department dept = departmentRepo.findById(deptId)
                .orElseThrow(() -> new NotFound(deptId + " not found"));

        if (!dept.getName().equals(request.name())
                && departmentRepo.existsByNameIgnoreCase(request.name())) {
            throw new AlreadyExists("Department already created");
        }

        User user = userRepo.findById(request.hodUserId())
                .orElseThrow(() -> new NotFound(request.hodUserId() + " not found"));

        departmentMapper.updateEntityFromRequest(request, dept);
        dept.setUpdatedAt(Instant.now());
        dept.setHod(user);

        return departmentMapper.toResponse(dept);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional
    public void deleteDepartment(UUID deptId) {
        Department dept = departmentRepo.findById(deptId)
                .orElseThrow(() -> new NotFound(deptId + " not found"));

        departmentRepo.delete(dept);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public DepartmentResponse getDepartment(UUID deptId) {
        Department dept = departmentRepo.findById(deptId)
                .orElseThrow(() -> new NotFound(deptId + " not found"));

        return departmentMapper.toResponse(dept);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<DepartmentResponse> getAllDepartments(Pageable pageable) {
        Page<Department> page = departmentRepo.findAll(pageable);

        return page.map(departmentMapper::toResponse);
    }
}
