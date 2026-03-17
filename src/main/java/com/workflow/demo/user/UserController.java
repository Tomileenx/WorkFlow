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
    public ResponseEntity<UserCreationResponse> createUser(
            @Valid @RequestBody RegisterRequest request
    ) {
        UserResponse response = userService.createUser(request);
        String message = "A password reset link has been sent to " + response.email();

        UserCreationResponse creationResponse = new UserCreationResponse(response, message);
        return ResponseEntity.status(HttpStatus.CREATED).body(creationResponse);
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

//    @PostMapping("workflow/admin/reset/password/user/{userId}")
//    public ResponseEntity<String> adminResetPassword(
//           @PathVariable UUID userId
//    ) {
//        userService.adminResetPassword(userId);
//
//        return ResponseEntity.ok(
//                "Temporary Password sent to user's email"
//        );
//    }

//    @PostMapping("/workflow/employee/change/temp/password")
//    public ResponseEntity<String> changeTempPassword(
//            @AuthenticationPrincipal UserPrincipal userPrincipal,
//            @Valid @RequestBody ChangeTempPasswordRequest request
//    ) {
//        employeeService.changeTempPassword(userPrincipal, request);
//        return ResponseEntity.ok("Temporary password successfully updated");
//    }
}
