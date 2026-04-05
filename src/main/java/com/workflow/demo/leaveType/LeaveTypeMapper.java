package com.workflow.demo.leaveType;


import com.workflow.demo.leaveApproval.LevelSummaryResponse;
import com.workflow.demo.level.Level;
import com.workflow.demo.level.LevelRequest;
import com.workflow.demo.level.LevelResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LeaveTypeMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    LeaveType toEntity(LeaveTypeRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(LeaveTypeRequest request, @MappingTarget LeaveType type);

    LeaveTypeResponse toResponse(LeaveType type);

    LeaveTypeSummary toSummary(LeaveType type);
}
