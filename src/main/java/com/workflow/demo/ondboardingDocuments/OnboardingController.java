package com.workflow.demo.ondboardingDocuments;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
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
public class OnboardingController {

    private final OnboardingService onboardingService;

    @PostMapping(value = "/workflow/hr/upload/onboarding/doc", consumes =  MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<OnboardingResponse> uploadDoc(
            @RequestPart("file") MultipartFile file
    ) {
        OnboardingResponse response = onboardingService.addDocument(file);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

//    @PutMapping("/workflow/hr/update/candidate/offer/{id}")
//    public ResponseEntity<CandidateOfferResponse> updateOffer(
//            @PathVariable UUID id,
//            @Valid @RequestBody CandidateOfferUpdateRequest request
//    ) {
//        CandidateOfferResponse response = offerService.updateOffer(id, request);
//        return ResponseEntity.ok(response);
//    }

    @DeleteMapping("/workflow/hr/delete/onboarding/doc/{documentId}")
    public ResponseEntity<Void> deleteDoc(
            @PathVariable UUID documentId
    ) {
        onboardingService.deleteDocument(documentId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/hr/onboarding/doc/{documentId}")
    public ResponseEntity<OnboardingResponse> getDoc(
            @PathVariable UUID documentId
    ) {
        OnboardingResponse response = onboardingService.getDocument(documentId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/onboarding/doc")
    public ResponseEntity<Page<OnboardingResponse>> getAllDocs(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<OnboardingResponse> responses =
                onboardingService.getAllDocuments(pageable);

        return ResponseEntity.ok(responses);
    }
}
