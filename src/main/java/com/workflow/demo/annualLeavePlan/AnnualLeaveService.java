package com.workflow.demo.annualLeavePlan;

import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.holidayManagement.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@AllArgsConstructor
public class AnnualLeaveService {
    private final AnnualLeaveRepo annualLeaveRepo;
    private final AnnualLeaveMapper annualLeaveMapper;

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public AnnualLeaveResponse createPlan(AnnualLeaveRequest request) {
        if (annualLeaveRepo.existsByPeriodTitle(request.periodTitle())) {
            throw new AlreadyExists(request.periodTitle() + " already exists");
        }

        AnnualLeavePlan plan = annualLeaveMapper.toEntity(request);

        AnnualLeavePlan saved = annualLeaveRepo.save(plan);
        return annualLeaveMapper.toResponse(saved);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional
    public AnnualLeaveResponse updatePlan(UUID id, AnnualLeaveRequest request) {
         AnnualLeavePlan plan = annualLeaveRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        if (!plan.getPeriodTitle().equals(request.periodTitle())
                && annualLeaveRepo.existsByPeriodTitle(request.periodTitle())) {
            throw new AlreadyExists("plan already created");
        }

        annualLeaveMapper.updateEntityFromRequest(request, plan);
        annualLeaveRepo.save(plan);

        return annualLeaveMapper.toResponse(plan);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public AnnualLeaveResponse getPlan(UUID id) {
        AnnualLeavePlan plan = annualLeaveRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        return annualLeaveMapper.toResponse(plan);
    }

    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    @Transactional(readOnly = true)
    public Page<AnnualLeaveResponse> getAllPlans(Pageable pageable) {
        Page<AnnualLeavePlan> page = annualLeaveRepo.findAll(pageable);

        return page.map(annualLeaveMapper::toResponse);
    }

    @Transactional
    @PreAuthorize("hasRole('HUMAN_RESOURCE')")
    public void deletePlan(UUID id) {
        AnnualLeavePlan plan = annualLeaveRepo.findById(id)
                .orElseThrow(() -> new NotFound(id + " not found"));

        annualLeaveRepo.delete(plan);
    }
}
