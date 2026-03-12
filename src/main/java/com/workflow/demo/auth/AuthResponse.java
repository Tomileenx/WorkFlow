package com.workflow.demo.auth;

public record AuthResponse(
        String token,

        String message
) {
}
