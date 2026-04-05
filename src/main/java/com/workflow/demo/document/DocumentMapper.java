package com.workflow.demo.document;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DocumentMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "originalFileName", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "filePath", ignore = true)
    @Mapping(target = "contentType", ignore = true)
    @Mapping(target = "size", ignore = true)
    @Mapping(target = "memo", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Document toEntity(SingleDocumentRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "originalFileName", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "filePath", ignore = true)
    @Mapping(target = "contentType", ignore = true)
    @Mapping(target = "size", ignore = true)
    @Mapping(target = "memo", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(SingleDocumentRequest request, @MappingTarget Document document);

    DocumentResponse toResponse(Document document);

    List<DocumentResponse> toResponseList(List<Document> documents);
}
