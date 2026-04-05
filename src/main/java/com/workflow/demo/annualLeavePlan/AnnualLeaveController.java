package com.workflow.demo.annualLeavePlan;

import com.workflow.demo.holidayManagement.HolidayRequest;
import com.workflow.demo.holidayManagement.HolidayResponse;
import com.workflow.demo.holidayManagement.HolidayService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@AllArgsConstructor
public class AnnualLeaveController {
    private final AnnualLeaveService leaveService;

    @PostMapping("/workflow/hr/create/annual/leave/plan")
    public ResponseEntity<AnnualLeaveResponse> createPlan(
            @Valid @RequestBody AnnualLeaveRequest request
    ) {
        AnnualLeaveResponse response = leaveService.createPlan(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/hr/update/annual/leave/plan/{id}")
    public ResponseEntity<AnnualLeaveResponse> updatePlan(
            @PathVariable UUID id,
            @Valid @RequestBody AnnualLeaveRequest request
    ) {
        AnnualLeaveResponse response = leaveService.updatePlan(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/annual/leave/plan/{id}")
    public ResponseEntity<AnnualLeaveResponse> getPlan(
            @PathVariable UUID id
    ) {
        AnnualLeaveResponse response = leaveService.getPlan(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/annual/leave/plans")
    public ResponseEntity<Page<AnnualLeaveResponse>> getAllPlans(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<AnnualLeaveResponse> responses =
                leaveService.getAllPlans(pageable);

        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/workflow/hr/delete/annual/leave/{id}")
    public ResponseEntity<Void> deletePlan(
            @PathVariable UUID id
    ) {
        leaveService.deletePlan(id);
        return ResponseEntity.noContent().build();
    }
}
