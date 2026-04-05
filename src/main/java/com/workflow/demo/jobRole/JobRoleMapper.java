package com.workflow.demo.jobRole;

import com.workflow.demo.candidateOffer.CandidateOffer;
import com.workflow.demo.candidateOffer.CandidateOfferRequest;
import com.workflow.demo.candidateOffer.CandidateOfferResponse;
import com.workflow.demo.candidateOffer.CandidateOfferUpdateRequest;
import com.workflow.demo.department.DepartmentMapper;
import com.workflow.demo.level.LevelMapper;
import com.workflow.demo.unit.UnitMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "Spring", uses = {DepartmentMapper.class, UnitMapper.class})
public interface JobRoleMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "unit", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    JobRole toEntity(JobRoleRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "unit", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(JobRoleRequest request, @MappingTarget JobRole jobRole);

    JobRoleResponse toResponse(JobRole jobRole);
}
