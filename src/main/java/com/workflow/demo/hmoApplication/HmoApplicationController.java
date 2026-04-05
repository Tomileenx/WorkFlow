package com.workflow.demo.hmoApplication;

import com.workflow.demo.config.UserPrincipal;
import com.workflow.demo.hmo.HmoRequest;
import com.workflow.demo.hmo.HmoResponse;
import com.workflow.demo.hmo.HmoService;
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
public class HmoApplicationController {
    private final HmoApplicationService hmoApplicationService;

    @PostMapping(
            value = "/workflow/employee/add/hmo/application",
            consumes =  MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<HmoApplicationResponse> addHmoApplication(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @RequestPart("request") HmoApplicationRequest request,
            @RequestPart("form") MultipartFile hmoFormPath
    ) {
        User user = userPrincipal.getUser();

        HmoApplicationResponse response = hmoApplicationService
                .addApplication(user, request, hmoFormPath);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/workflow/employee/hmo/application/{id}")
    public ResponseEntity<HmoApplicationResponse> getHmoApplication(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @PathVariable UUID id
    ) {
        User user = userPrincipal.getUser();

        HmoApplicationResponse response = hmoApplicationService.getApplication(user, id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/employee/hmo/applications")
    public ResponseEntity<Page<HmoApplicationResponse>> getAllHmoApplications(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        User user = userPrincipal.getUser();

        Page<HmoApplicationResponse> responses =
                hmoApplicationService.getAllApplications(user, pageable);

        return ResponseEntity.ok(responses);
    }
}
