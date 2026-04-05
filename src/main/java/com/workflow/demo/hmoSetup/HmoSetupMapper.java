package com.workflow.demo.hmoSetup;

import com.workflow.demo.hmo.*;
import com.workflow.demo.user.UserMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {UserMapper.class, HmoMapper.class})
public interface HmoSetupMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "hmo", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    HmoSetup toEntity(HmoSetupRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "hmo", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(HmoSetupRequest request, @MappingTarget HmoSetup setup);

    HmoSetupResponse toResponse(HmoSetup setup);
}
