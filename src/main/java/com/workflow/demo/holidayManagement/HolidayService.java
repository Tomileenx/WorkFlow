package com.workflow.demo.holidayManagement;

import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.jobRole.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@AllArgsConstructor
public class HolidayService {
    private final HolidayRepo holidayRepo;
    private final HolidayMapper holidayMapper;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public HolidayResponse createHoliday(HolidayRequest request) {
        if (holidayRepo.existsByHolidayTitle(request.holidayTitle())) {
            throw new AlreadyExists(request.holidayTitle() + " already exists");
        }

        HolidayManagement holiday = holidayMapper.toEntity(request);
        holidayRepo.save(holiday);

        return holidayMapper.toResponse(holiday);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public HolidayResponse updateHoliday(UUID id, HolidayRequest request) {
        HolidayManagement holiday = holidayRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        holidayMapper.updateEntityFromRequest(request, holiday);
        holidayRepo.save(holiday);

        return holidayMapper.toResponse(holiday);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public HolidayResponse getHoliday(UUID id) {
        HolidayManagement holiday = holidayRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        return holidayMapper.toResponse(holiday);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<HolidayResponse> getAllHolidays(Pageable pageable) {
        Page<HolidayManagement> page = holidayRepo.findAll(pageable);

        return page.map(holidayMapper::toResponse);
    }

    @Transactional
    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    public void deleteHoliday(UUID id) {
        HolidayManagement holiday = holidayRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        holidayRepo.delete(holiday);
    }
}
