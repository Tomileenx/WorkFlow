package com.workflow.demo.user;

import com.workflow.demo.department.UserSummaryResponse;
import com.workflow.demo.designation.Designation;
import com.workflow.demo.designation.DesignationMapper;
import com.workflow.demo.leaveApproval.RoleSummaryResponse;
import com.workflow.demo.role.Role;
import com.workflow.demo.role.RoleMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {RoleMapper.class, DesignationMapper.class})
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "designation", ignore = true)
    @Mapping(target = "accountStatus", ignore = true)
    @Mapping(target = "passwordResetToken", ignore = true)
    @Mapping(target = "passwordResetExpiry", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "userRoles", ignore = true)
    User toEntity(RegisterRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "designation", ignore = true)
    @Mapping(target = "passwordResetToken", ignore = true)
    @Mapping(target = "passwordResetExpiry", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "userRoles", ignore = true)
    void updateEntityFromRequest(RegisterRequest request, @MappingTarget User user);

    @Mapping(
            target = "roles",
            expression = "java(mapRoles(user))"
    )
    UserResponse toResponse(User user);


    @Mapping(target = "userResponse", source = "user")
    @Mapping(target = "message", expression = "java(\"User created successfully\")")
    UserCreationResponse toCreationResponse(User user);

    @Mapping(
            target = "name",
            expression = "java(user.getFirstName() + \" \" + user.getLastName())")
    UserSummaryResponse toSummary(User user);


    default Set<RoleSummaryResponse> mapRoles(User user) {
        if (user.getUserRoles() == null) return Set.of();

        return user.getUserRoles()
                .stream()
                .map(userRole -> toRoleSummary(userRole.getRole()))
                .collect(Collectors.toSet());
    }
    RoleSummaryResponse toRoleSummary(Role role);


    DesignationSummaryResponse toSummary(Designation designation);
}
