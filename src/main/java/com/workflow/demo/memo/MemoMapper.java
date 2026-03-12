package com.workflow.demo.memo;

import com.workflow.demo.department.DepartmentMapper;
import com.workflow.demo.document.Document;
import com.workflow.demo.document.DocumentResponse;
import jakarta.persistence.ManyToOne;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring", uses = DepartmentMapper.class)
public interface MemoMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "documents", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Memo toEntity(MemoRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "documents", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(MemoUpdateRequest request, @MappingTarget Memo memo);

    MemoResponse toResponse(Memo memo);
}
