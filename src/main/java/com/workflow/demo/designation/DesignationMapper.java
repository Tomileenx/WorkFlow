package com.workflow.demo.designation;

import com.workflow.demo.department.DepartmentMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = DepartmentMapper.class)
public interface DesignationMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "department", ignore = true)
    Designation toEntity(DesignationRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "department", ignore = true)
    void updateEntityFromRequest(DesignationRequest request, @MappingTarget Designation designation);

    DesignationResponse toResponse(Designation designation);
}
