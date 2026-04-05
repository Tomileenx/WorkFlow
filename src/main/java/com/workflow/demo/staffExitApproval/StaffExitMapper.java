package com.workflow.demo.staffExitApproval;

import com.workflow.demo.designation.DesignationMapper;
import com.workflow.demo.leaveApproval.RoleSummaryResponse;
import com.workflow.demo.role.Role;
import com.workflow.demo.role.RoleRequest;
import com.workflow.demo.role.RoleResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = DesignationMapper.class)
public interface StaffExitMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "designation", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    StaffExitApproval toEntity(StaffExitRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "designation", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(StaffExitRequest request, @MappingTarget StaffExitApproval staffExit);

    StaffExitResponse toResponse(StaffExitApproval staffExit);
}
