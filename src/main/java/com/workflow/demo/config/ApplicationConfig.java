package com.workflow.demo.config;

import com.workflow.demo.enumFolder.AccountStatus;
import com.workflow.demo.user.User;
import com.workflow.demo.user.UserRepo;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.userRoles.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.workflow.demo.role.Role;
import com.workflow.demo.role.RoleRepo;

import java.time.Instant;
import java.util.Map;

@Configuration
@RequiredArgsConstructor
public class ApplicationConfig {
    private final UserRepo userRepo;
    private final RoleRepo roleRepo;

    @Value("${ADMIN_PASS}")
    private String adminPassword;

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration
    ) {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public CommandLineRunner commandLineRunner(
            UserRepo userRepo,
            RoleRepo roleRepo,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            Map<String, String> roles = Map.of(
                    "ADMIN", "System administrator with full access",
                    "HUMAN RESOURCE", "Human resources personnel",
                    "EMPLOYEE", "Regular employee with limited access",
                    "CANDIDATE", "Job applicant with onboarding access",
                    "HOD", "Head of departments"
            );

            for (Map.Entry<String, String> entry : roles.entrySet()) {
                String name = entry.getKey();
                String description = entry.getValue();

                if (!roleRepo.existsByNameIgnoreCase(name)) {
                    Role role = new Role();
                    role.setName(name);
                    role.setDescription(description);
                    roleRepo.save(role);
                }
            }

            if (userRepo.findByEmailIgnoreCase("admin@example.com").isEmpty()) {

                Role adminRole = roleRepo.findByName("ADMIN")
                        .orElseThrow(() -> new NotFound("Admin role not found"));

                User admin = new User();
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode(adminPassword));
                admin.setFirstLogin(false);
                admin.setAccountStatus(AccountStatus.ACTIVE);
                admin.setCreatedAt(Instant.now());

                UserRole adminUserRole = new UserRole();
                adminUserRole.setUser(admin);
                adminUserRole.setRole(adminRole);

                admin.getUserRoles().add(adminUserRole);

                userRepo.save(admin);

                System.out.println("Admin user created successfully");
            }
        };
    }
}
