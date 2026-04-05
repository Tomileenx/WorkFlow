package com.workflow.demo.annualLeavePlan;

import com.workflow.demo.holidayManagement.HolidayManagement;
import com.workflow.demo.holidayManagement.HolidayRequest;
import com.workflow.demo.holidayManagement.HolidayResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AnnualLeaveMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    AnnualLeavePlan toEntity(AnnualLeaveRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(AnnualLeaveRequest request, @MappingTarget AnnualLeavePlan plan);

    AnnualLeaveResponse toResponse(AnnualLeavePlan plan);
}
