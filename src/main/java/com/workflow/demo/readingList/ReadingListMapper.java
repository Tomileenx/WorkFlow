package com.workflow.demo.readingList;

import com.workflow.demo.ondboardingDocuments.OnboardingDocument;
import com.workflow.demo.ondboardingDocuments.OnboardingRequest;
import com.workflow.demo.ondboardingDocuments.OnboardingResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ReadingListMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "title", ignore = true)
    @Mapping(target = "originalFileName", ignore = true)
    @Mapping(target = "filePath", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "contentType", ignore = true)
    @Mapping(target = "size", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    ReadingList toEntity(ReadingListRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "originalFileName", ignore = true)
    @Mapping(target = "filePath", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "contentType", ignore = true)
    @Mapping(target = "size", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(ReadingListRequest request, @MappingTarget ReadingList list);

    ReadingListResponse toResponse(ReadingList list);

}
