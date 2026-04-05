package com.workflow.demo.holidayManagement;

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
public class HolidayController {
    private final HolidayService holidayService;

    @PostMapping("/workflow/hr/create/holiday")
    public ResponseEntity<HolidayResponse> createHoliday(
            @Valid @RequestBody HolidayRequest request
    ) {
        HolidayResponse response = holidayService.createHoliday(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/hr/update/holiday/{id}")
    public ResponseEntity<HolidayResponse> updateHoliday(
            @PathVariable UUID id,
            @Valid @RequestBody HolidayRequest request
    ) {
        HolidayResponse response = holidayService.updateHoliday(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/holiday/{id}")
    public ResponseEntity<HolidayResponse> getHoliday(
            @PathVariable UUID id
    ) {
        HolidayResponse response = holidayService.getHoliday(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/job/holidays")
    public ResponseEntity<Page<HolidayResponse>> getAllHolidays(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<HolidayResponse> responses =
                holidayService.getAllHolidays(pageable);

        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/workflow/hr/delete/holiday/{id}")
    public ResponseEntity<Void> deleteHoliday(
            @PathVariable UUID id
    ) {
        holidayService.deleteHoliday(id);
        return ResponseEntity.noContent().build();
    }
}
