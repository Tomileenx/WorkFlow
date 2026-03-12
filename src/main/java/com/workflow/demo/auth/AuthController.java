package com.workflow.demo.auth;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("workflow/account/login")
    public AuthResponse login(
            @Valid @RequestBody LoginRequest request
    ) {
        return  authService.login(request);

    }
}
