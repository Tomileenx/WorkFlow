package com.workflow.demo.resignationForm;

import com.workflow.demo.config.UserPrincipal;
import com.workflow.demo.hmoApplication.HmoApplicationRequest;
import com.workflow.demo.hmoApplication.HmoApplicationResponse;
import com.workflow.demo.hmoApplication.HmoApplicationService;
import com.workflow.demo.user.User;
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
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@AllArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class ResignationController {
    private final ResignationFormService resignationFormService;

    @PostMapping(
            value = "/workflow/employee/create/resignation/form",
            consumes =  MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ResignationFormResponse> createForm(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @RequestPart("request") ResignationFormRequest request,
            @RequestPart("letter") MultipartFile letter
    ) {
        User user = userPrincipal.getUser();

        ResignationFormResponse response = resignationFormService
                .createForm(user, request, letter);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

//    @GetMapping("/workflow/employee/hmo/application/{id}")
//    public ResponseEntity<HmoApplicationResponse> getHmoApplication(
//            @AuthenticationPrincipal UserPrincipal userPrincipal,
//            @PathVariable UUID id
//    ) {
//        User user = userPrincipal.getUser();
//
//        HmoApplicationResponse response = hmoApplicationService.getApplication(user, id);
//        return ResponseEntity.ok(response);
//    }
//
//    @GetMapping("/workflow/employee/hmo/applications")
//    public ResponseEntity<Page<HmoApplicationResponse>> getAllHmoApplications(
//            @AuthenticationPrincipal UserPrincipal userPrincipal,
//            @ParameterObject
//            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
//            Pageable pageable
//    ) {
//        User user = userPrincipal.getUser();
//
//        Page<HmoApplicationResponse> responses =
//                hmoApplicationService.getAllApplications(user, pageable);
//
//        return ResponseEntity.ok(responses);
//    }
}
