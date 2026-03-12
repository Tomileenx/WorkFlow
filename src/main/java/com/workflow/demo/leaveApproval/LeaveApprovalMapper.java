package com.workflow.demo.leaveApproval;

import com.workflow.demo.department.DepartmentMapper;
import com.workflow.demo.designation.Designation;
import com.workflow.demo.designation.DesignationRequest;
import com.workflow.demo.designation.DesignationResponse;
import com.workflow.demo.level.LevelMapper;
import com.workflow.demo.role.RoleMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {RoleMapper.class, DepartmentMapper.class, LevelMapper.class})
public interface LeaveApprovalMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "approvalLevel", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    LeaveApproval toEntity(LeaveApprovalRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "approvalLevel", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(LeaveApprovalRequest request, @MappingTarget LeaveApproval leaveApproval);

    LeaveApprovalResponse toResponse(LeaveApproval leaveApproval);
}
