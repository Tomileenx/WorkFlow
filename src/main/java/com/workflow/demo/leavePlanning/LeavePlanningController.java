package com.workflow.demo.leavePlanning;

import com.workflow.demo.config.UserPrincipal;
import com.workflow.demo.staffExitApproval.StaffExitRequest;
import com.workflow.demo.staffExitApproval.StaffExitResponse;
import com.workflow.demo.staffExitApproval.StaffExitService;
import com.workflow.demo.user.User;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@AllArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class LeavePlanningController {
    private final LeavePlanningService leavePlanningService;

    @PostMapping("/workflow/employee/create/leave/planning")
    public ResponseEntity<LeavePlanningResponse> createPlanning(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @Valid @RequestBody LeavePlanningRequest request
    ) {
        User user = userPrincipal.getUser();

        LeavePlanningResponse response = leavePlanningService.createPlanning(user, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/employee/update/leave/planning/{planningId}")
    public ResponseEntity<LeavePlanningResponse> updatePlanning(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @PathVariable UUID planningId,
            @Valid @RequestBody LeavePlanningRequest request
    ) {
        User user = userPrincipal.getUser();

        LeavePlanningResponse response = leavePlanningService
                .updatePlanning(user, planningId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/employee/leave/planning/{planningId}")
    public ResponseEntity<LeavePlanningResponse> getPlanning(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @PathVariable UUID planningId
    ) {
        User user = userPrincipal.getUser();

        LeavePlanningResponse response = leavePlanningService.getPlanning(user, planningId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/employee/leave/planning")
    public ResponseEntity<Page<LeavePlanningResponse>> getAllPlanning(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @ParameterObject
            @PageableDefault(
                    page = 0,
                    size = 10,
                    sort = "date",
                    direction = Sort.Direction.ASC
            )
            Pageable pageable
    ) {
        User user = userPrincipal.getUser();

        Page<LeavePlanningResponse> responses =
                leavePlanningService.getAllPlanning(user, pageable);

        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/workflow/employee/delete/leave/planning/{planningId}")
    public ResponseEntity<Void> deletePlanning(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @PathVariable UUID planningId
    ) {
        User user = userPrincipal.getUser();

        leavePlanningService.deletePlanning(user, planningId);
        return ResponseEntity.noContent().build();
    }
}
