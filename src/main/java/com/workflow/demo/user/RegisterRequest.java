package com.workflow.demo.user;

import com.workflow.demo.enumFolder.AccountStatus;
import com.workflow.demo.enumFolder.EmploymentType;
import com.workflow.demo.enumFolder.GenderType;
import com.workflow.demo.role.Role;
import jakarta.validation.constraints.*;

import java.util.Set;
import java.util.UUID;

public record RegisterRequest(
        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,

        @Email(message = "Invalid email format")
        @NotBlank(message = "Email is required")
        String email,

        @NotNull(message = "Gender is required")
        GenderType gender,

        @NotBlank(message = "Last name is required")
        String subsidiary,

        @NotNull(message = "Designation id cannot be blank")
        UUID designationId,

        @NotNull(message = "Type of employment cannot be null")
        EmploymentType employmentType,

        @NotNull(message = "Account Status cannot be null")
        AccountStatus accountStatus,

        Set<UUID> roleIds
) {
}
