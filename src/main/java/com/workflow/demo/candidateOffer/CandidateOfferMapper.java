package com.workflow.demo.candidateOffer;

import com.workflow.demo.department.DepartmentMapper;
import com.workflow.demo.level.LevelMapper;
import com.workflow.demo.unit.UnitMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {DepartmentMapper.class, UnitMapper.class, LevelMapper.class})
public interface CandidateOfferMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "unit", ignore = true)
    @Mapping(target = "level", ignore = true)
    @Mapping(target = "officialEmail", ignore = true)
    @Mapping(target = "comment", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    CandidateOffer toEntity(CandidateOfferRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "candidateName", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "unit", ignore = true)
    @Mapping(target = "level", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "proposedStartDate", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(CandidateOfferUpdateRequest request, @MappingTarget CandidateOffer offer);

    CandidateOfferResponse toResponse(CandidateOffer offer);
}
