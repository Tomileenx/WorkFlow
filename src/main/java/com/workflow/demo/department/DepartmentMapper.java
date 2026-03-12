package com.workflow.demo.department;

import com.workflow.demo.designation.DepartmentSummaryResponse;
import com.workflow.demo.user.User;
import com.workflow.demo.user.UserMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface DepartmentMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hod", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Department toEntity(DepartmentRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hod", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(DepartmentRequest request, @MappingTarget Department department);

    DepartmentResponse toResponse(Department department);

    DepartmentSummaryResponse toSummary(Department department);
}
