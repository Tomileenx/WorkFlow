package com.workflow.demo.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ChangeTempPasswordRequest(
        @NotBlank(message = "Temporary password is required")
        String tempPassword,

        @Size(min = 8, message = "Password must at least eight characters")
        @NotBlank(message = "Password is required")
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
                message = "Password must contain uppercase, lowercase, number, and special character"
        )
        String newPassword,

        @NotBlank(message = "Confirm Password is required")
        String confirmNewPassword
) {
}
