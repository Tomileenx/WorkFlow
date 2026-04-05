package com.workflow.demo.leavePlanning;

import com.workflow.demo.exception.AlreadyExists;
import com.workflow.demo.exception.BadRequest;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.leaveType.*;
import com.workflow.demo.user.User;
import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.UUID;

@Service
@AllArgsConstructor
public class LeavePlanningService {
    private final LeavePlanningRepo leavePlanningRepo;
    private final LeavePlanningMapper leavePlanningMapper;
    private final LeaveTypeRepo leaveTypeRepo;

    @PreAuthorize("hasRole('EMPLOYEE')")
    @Transactional
    public LeavePlanningResponse createPlanning(User user, LeavePlanningRequest request) {
        if (leavePlanningRepo.existsByUser_IdAndLeaveType_IdAndDate(
                user.getId(),
                request.leaveTypeId(),
                request.date())
        ) {
            throw new AlreadyExists("Leave planning already exists");
        }

        if (request.date() == null) {
            throw new BadRequest("Date is required");
        }

        if (request.date().isBefore(LocalDate.now())) {
            throw new BadRequest("Cannot plan leave in the past");
        }

        LeaveType leaveType = leaveTypeRepo.findById(request.leaveTypeId())
                .orElseThrow(() -> new NotFound(request.leaveTypeId() + " not found"));

        LeavePlanning planning = leavePlanningMapper.toEntity(request);
        planning.setLeaveType(leaveType);
        planning.setUser(user);

        try {
            LeavePlanning saved = leavePlanningRepo.save(planning);
            return leavePlanningMapper.toResponse(saved);
        } catch (DataIntegrityViolationException ex) {
            throw new AlreadyExists("Leave planning already exists");
        }
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @Transactional
    public LeavePlanningResponse updatePlanning(User user, UUID planningId, LeavePlanningRequest request) {
        LeavePlanning planning = leavePlanningRepo.findByIdAndUser_Id(planningId, user.getId())
                .orElseThrow(() -> new NotFound("planning not found"));

        LeaveType leaveType = leaveTypeRepo.findById(request.leaveTypeId())
                .orElseThrow(() -> new NotFound(request.leaveTypeId()
                        + " not found"));

        if (leavePlanningRepo.existsByUser_IdAndLeaveType_IdAndDateAndIdNot(
                user.getId(),
                request.leaveTypeId(),
                request.date(),
                planningId
        )) {
            throw new AlreadyExists("Leave type already created");
        }

        leavePlanningMapper.updateEntityFromRequest(request, planning);
        planning.setLeaveType(leaveType);

        return leavePlanningMapper.toResponse(planning);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @Transactional
    public void deletePlanning(User user, UUID planningId) {
        LeavePlanning planning = leavePlanningRepo.findByIdAndUser_Id(planningId, user.getId())
                .orElseThrow(() -> new NotFound("planning not found"));

        leavePlanningRepo.delete(planning);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @Transactional(readOnly = true)
    public LeavePlanningResponse getPlanning(User user, UUID planningId) {
        LeavePlanning planning = leavePlanningRepo.findByIdAndUser_Id(planningId, user.getId())
                .orElseThrow(() -> new NotFound("planning not found"));

        return leavePlanningMapper.toResponse(planning);
    }

    @PreAuthorize("hasRole('EMPLOYEE')")
    @Transactional(readOnly = true)
    public Page<LeavePlanningResponse> getAllPlanning(User user, Pageable pageable) {
        if (pageable.getPageSize() > 20) {
            pageable = PageRequest.of(pageable.getPageNumber(), 20, pageable.getSort());
        }

        Page<LeavePlanning> page = leavePlanningRepo.findAllByUser_Id(pageable, user.getId());

        return page.map(leavePlanningMapper::toResponse);
    }
}
