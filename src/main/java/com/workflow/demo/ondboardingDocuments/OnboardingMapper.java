package com.workflow.demo.ondboardingDocuments;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface OnboardingMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "document", ignore = true)
    @Mapping(target = "originalFileName", ignore = true)
    @Mapping(target = "filePath", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "contentType", ignore = true)
    @Mapping(target = "size", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    OnboardingDocument toEntity(OnboardingRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "originalFileName", ignore = true)
    @Mapping(target = "filePath", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "contentType", ignore = true)
    @Mapping(target = "size", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(OnboardingRequest request, @MappingTarget OnboardingDocument document);

    OnboardingResponse toResponse(OnboardingDocument document);

}
