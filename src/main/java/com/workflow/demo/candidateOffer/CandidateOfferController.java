package com.workflow.demo.candidateOffer;

import com.workflow.demo.department.DepartmentResponse;
import com.workflow.demo.enumFolder.CandidateStatus;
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
public class CandidateOfferController {
    private final CandidateOfferService offerService;

    @PostMapping("/workflow/hr/create/candidate/offer")
    public ResponseEntity<CandidateOfferResponse> createOffer(
            @Valid @RequestBody CandidateOfferRequest request
    ) {
        CandidateOfferResponse response = offerService.createOffer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/hr/update/candidate/offer/{id}")
    public ResponseEntity<CandidateOfferResponse> updateOffer(
            @PathVariable UUID id,
            @Valid @RequestBody CandidateOfferUpdateRequest request
    ) {
        CandidateOfferResponse response = offerService.updateOffer(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/candidate/offer/{id}")
    public ResponseEntity<CandidateOfferResponse> getOffer(
            @PathVariable UUID id
    ) {
        CandidateOfferResponse response = offerService.getOffer(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/candidate/offers")
    public ResponseEntity<Page<CandidateOfferResponse>> getAllOffers(
            @RequestParam CandidateStatus status,
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<CandidateOfferResponse> responses =
                offerService.getAllOffers(status,pageable);

        return ResponseEntity.ok(responses);
    }
}

