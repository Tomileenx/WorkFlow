package com.workflow.demo.user;

import com.workflow.demo.config.TokenService;
import com.workflow.demo.designation.Designation;
import com.workflow.demo.designation.DesignationRepo;
import com.workflow.demo.email.EmailService;
import com.workflow.demo.enumFolder.AccountStatus;
import com.workflow.demo.enumFolder.PasswordEmailType;
import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.role.Role;
import com.workflow.demo.role.RoleRepo;
import com.workflow.demo.userRoles.UserRole;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final RoleRepo roleRepo;
    private final DesignationRepo designationRepo;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;
    private final EmailService emailService;
    private final UserMapper userMapper;

    private static final String BASIC_SYSTEM_ROLES = "EMPLOYEE";

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public UserResponse createUser(RegisterRequest request) {
        if (userRepo.existsByEmailIgnoreCase(request.email())) {
            throw new AlreadyExists(request.email() + " already exist");
        }

        Designation designation = designationRepo.findById(request.designationId())
                .orElseThrow(() -> new NotFound(request.designationId() + " not found"));

        User user = userMapper.toEntity(request);
        user.setDesignation(designation);
        user.setAccountStatus(AccountStatus.ACTIVE);

        Set<Role> requestedRoles =
                request.roleIds() != null
                ? validateAndFetchRoles(request.roleIds())
                : new HashSet<>();

        Role employeeRole = roleRepo.findByName(BASIC_SYSTEM_ROLES)
                .orElseThrow(() -> new NotFound("EMPLOYEE role not found"));

        requestedRoles.add(employeeRole);

        System.out.println("Requested roles: " + requestedRoles.stream()
                .map(Role::getName)
                .collect(Collectors.toSet()));

        syncUserRoles(user, requestedRoles);

        userRepo.save(user);

        String token = tokenService.generateToken(32);
        user.setPasswordResetToken(token);
        String resetLink = "https://app.com/workflow/account/reset/password?token=" + token;
        user.setPasswordResetExpiry(Instant.now().plus(15, ChronoUnit.MINUTES));
        emailService.sendPasswordResetLink(user.getEmail(), resetLink, PasswordEmailType.CREATE_PASSWORD);

        return userMapper.toResponse(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public UserResponse updateUser(UUID userId, RegisterRequest request) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new NotFound(userId + " not found"));

        if (!user.getEmail().equals(request.email())
                && userRepo.existsByEmailIgnoreCase(request.email())) {
            throw new AlreadyExists("Email already in use");
        }

        Designation designation = designationRepo.findById(request.designationId())
                .orElseThrow(() -> new NotFound(request.designationId() + " not found"));

        Set<Role> requestedRoles =
                request.roleIds() != null
                ? validateAndFetchRoles(request.roleIds())
                : new HashSet<>();

        Role employeeRole = roleRepo.findByName(BASIC_SYSTEM_ROLES)
                .orElseThrow(() -> new NotFound("EMPLOYEE role not found"));

        requestedRoles.add(employeeRole);

        syncUserRoles(user, requestedRoles);

        userMapper.updateEntityFromRequest(request, user);
        user.setDesignation(designation);

        return userMapper.toResponse(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public void deleteUser(UUID userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new NotFound(userId + " not found"));

        user.setAccountStatus(AccountStatus.INACTIVE);

        userRepo.save(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public UserResponse getUser(UUID userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new NotFound(userId + " not found"));

        return userMapper.toResponse(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public Page<UserResponse> getAllUsers(Pageable pageable) {
        Page<User> page = userRepo.findByUserRoles_Role_NameAndAccountStatus(
                "EMPLOYEE",
                AccountStatus.ACTIVE,
                pageable
        );

        return page.map(userMapper::toResponse);
    }

//    @PreAuthorize("hasRole('ADMIN')")
//    @Transactional
//    public void adminResetPassword(UUID userId) {
//        User user = userRepo.findById(userId)
//                .orElseThrow(() -> new NotFound(userId + " not found"));
//
//        String tempPassword = PasswordUtil.generate(13);
//        user.setPassword(passwordEncoder.encode(tempPassword));
//
//        userRepo.save(user);
//
//        emailService.sendTemporaryPassword(user.getEmail(), tempPassword);
//    }

    private Set<Role> validateAndFetchRoles(Set<UUID> roleIds) {
        if (roleIds == null || roleIds.isEmpty()) {
            return new HashSet<>();
        }

        Set<Role> roles = new HashSet<>(roleRepo.findAllById(roleIds));

        if (roles.size() != roleIds.size()) {
            Set<UUID> foundIds = roles.stream()
                    .map(Role::getId)
                    .collect(Collectors.toSet());

            Set<UUID> missingIds = new HashSet<>(roleIds);
            missingIds.removeAll(foundIds);

            throw new NotFound("The following roles do not exist " + missingIds);
        }

        return roles;
    }

    private void syncUserRoles(User user, Set<Role> newRoles) {
        Set<Role> currentRoles = user.getUserRoles().stream()
                .map(UserRole::getRole)
                .collect(Collectors.toSet());

        user.getUserRoles().removeIf(userRole ->
                !newRoles.contains(userRole.getRole()));

        for (Role role : newRoles) {
            if (!currentRoles.contains(role)) {
                UserRole userRole = new UserRole();
                userRole.setUser(user);
                userRole.setRole(role);
                user.getUserRoles().add(userRole);
            }
        }
    }
}
