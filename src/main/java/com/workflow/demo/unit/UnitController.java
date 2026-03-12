package com.workflow.demo.unit;

import com.workflow.demo.memo.MemoResponse;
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
public class UnitController {
    private final UnitService unitService;

    @PostMapping("/workflow/admin/create/unit")
    public ResponseEntity<UnitResponse> createUnit(
            @Valid @RequestBody UnitRequest request
    ) {
        UnitResponse response = unitService.createUnit(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/admin/update/unit/{unitId}")
    public ResponseEntity<UnitResponse> updateUnit(
            @PathVariable UUID unitId,
            @Valid @RequestBody UnitRequest request
    ) {
        UnitResponse response = unitService.updateUnit(unitId, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/unit/{unitId}")
    public ResponseEntity<UnitResponse> getUnit(
            @PathVariable UUID unitId
    ) {
        UnitResponse response = unitService.getUnit(unitId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/units")
    public ResponseEntity<Page<UnitResponse>> getAllUnits(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<UnitResponse> unitResponses = unitService.getAllUnits(pageable);
        return ResponseEntity.ok(unitResponses);
    }

    @DeleteMapping("/workflow/admin/delete/unit/{unitId}")
    public ResponseEntity<Void> deleteUnit(
            @PathVariable UUID unitId
    ) {
        unitService.deleteUnit(unitId);
        return ResponseEntity.noContent().build();
    }
}
