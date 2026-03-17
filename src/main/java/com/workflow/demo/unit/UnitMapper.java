package com.workflow.demo.unit;

import com.workflow.demo.department.DepartmentMapper;
import com.workflow.demo.user.UserMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {DepartmentMapper.class, UserMapper.class})
public interface UnitMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "unitLead", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Unit toEntity(UnitRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "unitLead", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(UnitRequest request, @MappingTarget Unit unit);

    UnitResponse toResponse(Unit unit);

    UnitSummaryResponse toSummary(Unit unit);
}
