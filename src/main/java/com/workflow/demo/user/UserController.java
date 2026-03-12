package com.workflow.demo.user;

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
public class UserController {
    private final UserService userService;

    @PostMapping("/workflow/admin/register/user")
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody RegisterRequest request
    ) {
        UserResponse response = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/workflow/admin/update/user/{userId}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable UUID userId,
            @Valid @RequestBody RegisterRequest request
    ) {
        UserResponse response = userService.updateUser(userId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/workflow/admin/delete/user/{userId}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable UUID userId
    ) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/workflow/admin/user/{userId}")
    public ResponseEntity<UserResponse> getUser(
           @PathVariable UUID userId
    ) {
        UserResponse response = userService.getUser(userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/workflow/admin/users")
    public ResponseEntity<Page<UserResponse>> getAllUsers(
            @ParameterObject
            @PageableDefault(sort = "id", direction = Sort.Direction.ASC)
            Pageable pageable
    ) {
        Page<UserResponse> userResponses = userService.getAllUsers(pageable);
        return ResponseEntity.ok(userResponses);
    }

//    @PostMapping("/workflow/employee/change/temp/password")
//    public ResponseEntity<String> changeTempPassword(
//            @AuthenticationPrincipal UserPrincipal userPrincipal,
//            @Valid @RequestBody ChangeTempPasswordRequest request
//    ) {
//        employeeService.changeTempPassword(userPrincipal, request);
//        return ResponseEntity.ok("Temporary password successfully updated");
//    }
}
