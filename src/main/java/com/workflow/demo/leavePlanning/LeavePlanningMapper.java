package com.workflow.demo.leavePlanning;

import com.workflow.demo.annualLeavePlan.AnnualLeavePlan;
import com.workflow.demo.annualLeavePlan.AnnualLeaveRequest;
import com.workflow.demo.annualLeavePlan.AnnualLeaveResponse;
import com.workflow.demo.leaveType.LeaveType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = LeaveType.class)
public interface LeavePlanningMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "leaveType", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    LeavePlanning toEntity(LeavePlanningRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "leaveType", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(LeavePlanningRequest request, @MappingTarget LeavePlanning planning);

    LeavePlanningResponse toResponse(LeavePlanning planning);
}
