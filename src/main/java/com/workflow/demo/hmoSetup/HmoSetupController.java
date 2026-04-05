package com.workflow.demo.hmoSetup;

import com.workflow.demo.hmo.HmoService;
import com.workflow.demo.holidayManagement.HolidayRequest;
import com.workflow.demo.holidayManagement.HolidayResponse;
import com.workflow.demo.holidayManagement.HolidayService;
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
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@AllArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class HmoSetupController {
    private final HmoSetupService hmoSetupService;

    @PostMapping("/workflow/hr/add/hmo/setup")
    public ResponseEntity<HmoSetupResponse> addSetup(
            @Valid @RequestBody HmoSetupRequest request
    ) {
        HmoSetupResponse response = hmoSetupService.addSetup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/hr/update/hmo/setup/{setupId}")
    public ResponseEntity<HmoSetupResponse> updateSetup(
            @PathVariable UUID setupId,
            @Valid @RequestBody HmoSetupRequest request
    ) {
        HmoSetupResponse response = hmoSetupService.updateSetup(setupId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/hmo/setup/{setupId}")
    public ResponseEntity<HmoSetupResponse> getSetup(
            @PathVariable UUID setupId
    ) {
        HmoSetupResponse response = hmoSetupService.getSetup(setupId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/hmo/setup")
    public ResponseEntity<Page<HmoSetupResponse>> getAllSetup(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<HmoSetupResponse> responses =
                hmoSetupService.getAllSetup(pageable);

        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/workflow/hr/delete/hmo/setup/{setupId}")
    public ResponseEntity<Void> deleteSetup(
            @PathVariable UUID setupId
    ) {
        hmoSetupService.deleteSetup(setupId);
        return ResponseEntity.noContent().build();
    }
}
