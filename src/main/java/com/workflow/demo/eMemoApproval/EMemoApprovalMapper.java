package com.workflow.demo.eMemoApproval;

import com.workflow.demo.level.LevelMapper;
import com.workflow.demo.user.UserMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {LevelMapper.class, UserMapper.class})
public interface EMemoApprovalMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "level", ignore = true)
    @Mapping(target = "officer", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    EMemoApproval toEntity(EMemoApprovalRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "level", ignore = true)
    @Mapping(target = "officer", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(EMemoApprovalRequest request, @MappingTarget EMemoApproval eMemoApproval);

    @Mapping(
            target = "officerType",
            expression = "java(eMemoApproval.getOfficerLabel())"
    )
    EmemoApprovalResponse toResponse(EMemoApproval eMemoApproval);
}
