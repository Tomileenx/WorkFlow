package com.workflow.demo.hmo;

import com.workflow.demo.holidayManagement.HolidayManagement;
import com.workflow.demo.holidayManagement.HolidayRequest;
import com.workflow.demo.holidayManagement.HolidayResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface HmoMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "newEntrantFormPath", ignore = true)
    @Mapping(target = "existingEmployeeFormPath", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Hmo toEntity(HmoRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "newEntrantFormPath", ignore = true)
    @Mapping(target = "existingEmployeeFormPath", ignore = true)
    @Mapping(target = "bucket", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromRequest(HmoRequest request, @MappingTarget Hmo hmo);

    HmoResponse toResponse(Hmo hmo);

    HmoSummaryResponse toSummary(Hmo Hmo);
}
