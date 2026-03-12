package com.workflow.demo.level;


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
public class LevelController {
    private final LevelService levelService;

    @PostMapping("/workflow/admin/create/level")
    public ResponseEntity<LevelResponse> createLevel(
            @Valid @RequestBody LevelRequest request
    ) {
        LevelResponse response = levelService.createLevel(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/admin/update/level/{levelId}")
    public ResponseEntity<LevelResponse> updateLevel(
            @PathVariable UUID levelId,
            @Valid @RequestBody LevelRequest request
    ) {
        LevelResponse response = levelService.updateLevel(levelId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/workflow/admin/delete/department/{levelId}")
    public ResponseEntity<Void> deleteLevel(
            @PathVariable UUID levelId
    ) {
        levelService.deleteLevel(levelId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/admin/leave/{levelId}")
    public ResponseEntity<LevelResponse> getLevel(
            @PathVariable UUID levelId
    ) {
        LevelResponse response = levelService.getLevel(levelId);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/level")
    public ResponseEntity<Page<LevelResponse>> getAllLevel(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<LevelResponse> levelResponses = levelService.getAllLevel(pageable);
        return ResponseEntity.ok(levelResponses);
    }
}
