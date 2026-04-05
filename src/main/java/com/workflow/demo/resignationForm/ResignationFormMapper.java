package com.workflow.demo.resignationForm;

import com.workflow.demo.readingList.ReadingList;
import com.workflow.demo.readingList.ReadingListRequest;
import com.workflow.demo.readingList.ReadingListResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ResignationFormMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "originalFileName", ignore = true)
    @Mapping(target = "resignationLetter", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    ResignationForm toEntity(ResignationFormRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "originalFileName", ignore = true)
    @Mapping(target = "resignationLetter", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(ResignationFormRequest request, @MappingTarget ResignationForm form);

    ResignationFormResponse toResponse(ResignationForm form);

}
