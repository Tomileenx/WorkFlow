package com.workflow.demo.hmo;

import com.workflow.demo.ondboardingDocuments.OnboardingResponse;
import com.workflow.demo.ondboardingDocuments.OnboardingService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@AllArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class HmoController {
    private final HmoService hmoService;

    @PostMapping(value = "/workflow/hr/add/hmo/service", consumes =  MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<HmoResponse> addHmo(
            @RequestPart("service") HmoRequest request,
            @RequestPart("newFile") MultipartFile newEntrantFile,
            @RequestPart("existingFile") MultipartFile existingFile
    ) {
        HmoResponse response = hmoService.addHmo(request, newEntrantFile, existingFile);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/hr/update/hmo/service/{hmoId}")
    public ResponseEntity<HmoResponse> updateHmo(
            @PathVariable UUID hmoId,
            @RequestPart("service") HmoRequest request,
            @RequestPart("newFile") MultipartFile newEntrantFile,
            @RequestPart("existingFile") MultipartFile existingFile
    ) {
        HmoResponse response = hmoService.updateHmo(hmoId, request, newEntrantFile, existingFile);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/workflow/hr/delete/hmo/service/{hmoId}")
    public ResponseEntity<Void> deleteHmo(
            @PathVariable UUID hmoId
    ) {
        hmoService.deleteHmo(hmoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/hr/hmo/service/{hmoId}")
    public ResponseEntity<HmoResponse> getHmo(
            @PathVariable UUID hmoId
    ) {
        HmoResponse response = hmoService.getHmo(hmoId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/hmo/service")
    public ResponseEntity<Page<HmoResponse>> getAllHmo(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<HmoResponse> responses =
                hmoService.getAllHmo(pageable);

        return ResponseEntity.ok(responses);
    }
}
