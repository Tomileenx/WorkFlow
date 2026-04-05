package com.workflow.demo.hmoApplication;

import com.workflow.demo.hmo.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = HmoMapper.class)
public interface HmoApplicationMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "hmo", ignore = true)
    @Mapping(target = "hmoFormPath", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "originalFileName", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    HmoApplication toEntity(HmoApplicationRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "hmo", ignore = true)
    @Mapping(target = "hmoFormPath", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "originalFileName", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(HmoApplicationRequest request, @MappingTarget HmoApplication hmoApplication);

//    HmoApplicationResponse toResponse(HmoApplication hmoApplication);
}
