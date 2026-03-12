package com.workflow.demo.role;

import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.level.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

@Service
@AllArgsConstructor
public class RoleService {
    private final RoleRepo roleRepo;
    private final RoleMapper roleMapper;

    private static final Set<String> BASIC_SYSTEM_ROLES = Set.of(
            "ADMIN",
            "EMPLOYEE",
            "HUMAN RESOURCE",
            "CANDIDATE",
            "HOD"
    );

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public RoleResponse createRole(RoleRequest request) {
         String roleName = request.name().toUpperCase();

         if (BASIC_SYSTEM_ROLES.contains(roleName)) {
             throw new AlreadyExists("Cannot recreate basic system roles");
         }

         if (roleRepo.existsByNameIgnoreCase(roleName)) {
            throw new AlreadyExists(roleName + " already exists");
         }

         Role role = roleMapper.toEntity(request);
         role.setName(roleName);
         role.setCreatedAt(Instant.now());

         try {
            roleRepo.save(role);
         } catch (DataIntegrityViolationException ex) {
            throw new AlreadyExists(roleName + " already exists");
         }

         return roleMapper.toResponse(role);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public RoleResponse updateRole(UUID roleId, RoleRequest request) {
        Role role = roleRepo.findById(roleId)
                .orElseThrow(() -> new NotFound(roleId + " not found"));

        if (BASIC_SYSTEM_ROLES.contains(role.getName())) {
            throw new AlreadyExists("Cannot rename basic system roles");
        }

        if (!role.getName().equals(request.name())
                && roleRepo.existsByNameIgnoreCase(request.name())) {
            throw new AlreadyExists("Role already created");
        }

        roleMapper.updateEntityFromRequest(request, role);
        role.setName(request.name().toUpperCase());
        role.setUpdatedAt(Instant.now());

        roleRepo.save(role);

        return roleMapper.toResponse(role);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public void deleteRole(UUID roleId) {
        Role role = roleRepo.findById(roleId)
                .orElseThrow(() -> new NotFound(roleId + " not found"));

        roleRepo.delete(role);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public RoleResponse getRole(UUID roleId) {
        Role role = roleRepo.findById(roleId)
                .orElseThrow(() -> new NotFound(roleId + " not found"));

        return roleMapper.toResponse(role);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public Page<RoleResponse> getAllRoles(Pageable pageable) {
        Page<Role> page = roleRepo.findAll(pageable);

        return page.map(roleMapper::toResponse);
    }
}
