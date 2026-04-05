package com.workflow.demo.readingList;

import com.workflow.demo.ondboardingDocuments.OnboardingRequest;
import com.workflow.demo.ondboardingDocuments.OnboardingResponse;
import com.workflow.demo.ondboardingDocuments.OnboardingService;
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
public class ReadingListController {

    private final ReadingListService readingListService;

    @PostMapping(
            value = "/workflow/hr/upload/reading/list",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ReadingListResponse> addList(
            @RequestPart("file") MultipartFile file
    ) {
        ReadingListResponse response = readingListService.addList(file);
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

    @DeleteMapping("/workflow/hr/delete/reading/list/{listId}")
    public ResponseEntity<Void> deleteList(
            @PathVariable UUID listId
    ) {
        readingListService.deleteList(listId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/hr/reading/list/{listId}")
    public ResponseEntity<ReadingListResponse> getList(
            @PathVariable UUID listId
    ) {
        ReadingListResponse response = readingListService.getList(listId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/hr/reading/lists")
    public ResponseEntity<Page<ReadingListResponse>> getAllLists(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<ReadingListResponse> responses =
                readingListService.getAllLists(pageable);

        return ResponseEntity.ok(responses);
    }
}
