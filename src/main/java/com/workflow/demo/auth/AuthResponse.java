package com.workflow.demo.auth;

import com.workflow.demo.department.UserSummaryResponse;
import lombok.Builder;

import java.util.UUID;

@Builder
public record AuthResponse(
        UserSummaryResponse user,
        boolean firstLogin,
        String token,
        String message
) {
}
