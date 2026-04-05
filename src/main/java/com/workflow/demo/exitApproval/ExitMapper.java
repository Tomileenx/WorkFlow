package com.workflow.demo.exitApproval;

import com.workflow.demo.designation.DesignationMapper;
import com.workflow.demo.staffExitApproval.StaffExitApproval;
import com.workflow.demo.staffExitApproval.StaffExitRequest;
import com.workflow.demo.staffExitApproval.StaffExitResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = DesignationMapper.class)
public interface ExitMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "designation", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    ExitApproval toEntity(ExitRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "designation", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(ExitRequest request, @MappingTarget ExitApproval exit);

    ExitResponse toResponse(ExitApproval exit);
}
