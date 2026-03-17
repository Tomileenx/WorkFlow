package com.workflow.demo.user;

public record UserCreationResponse(
        UserResponse userResponse,
        String message
) {
}
