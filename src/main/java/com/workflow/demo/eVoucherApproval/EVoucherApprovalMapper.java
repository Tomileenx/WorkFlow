package com.workflow.demo.eVoucherApproval;

import com.workflow.demo.department.DepartmentMapper;
import com.workflow.demo.user.UserMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {DepartmentMapper.class, UserMapper.class})
public interface EVoucherApprovalMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "level", ignore = true)
    @Mapping(target = "approvalOfficers", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    EVoucherApproval toEntity(EVoucherApprovalRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "level", ignore = true)
    @Mapping(target = "approvalOfficers", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(EVoucherApprovalRequest request, @MappingTarget EVoucherApproval eVoucherApproval);

    EVoucherApprovalResponse toResponse(EVoucherApproval eVoucherApproval);
}
