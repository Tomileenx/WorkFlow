package com.workflow.demo.auth;

import com.workflow.demo.config.TokenService;
import com.workflow.demo.enumFolder.AccountStatus;
import com.workflow.demo.enumFolder.PasswordEmailType;
import com.workflow.demo.exception.BadRequest;
import com.workflow.demo.exception.NotFound;
import com.workflow.demo.exception.Unauthorized;
import com.workflow.demo.user.UserMapper;
import com.workflow.demo.user.UserRepo;
import com.workflow.demo.user.User;
import com.workflow.demo.config.JwtService;
import com.workflow.demo.config.UserPrincipal;
import com.workflow.demo.email.EmailService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
@AllArgsConstructor
public class AuthService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final EmailService emailService;
    private final TokenService tokenService;
    private final UserMapper userMapper;

    @Transactional
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        User user = userRepo.findByEmailIgnoreCase(request.email())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if (user.getAccountStatus() == AccountStatus.INACTIVE) {
            throw new DisabledException("Account is Inactive");
        }

        String token = jwtService.generateToken(new UserPrincipal(user));

        return AuthResponse.builder()
                .user(userMapper.toSummary(user))
                .token(token)
                .message("Login is successful")
                .firstLogin(false)
                .build();
    }

    @Transactional
    public void forgotPassword(ForgotPasswordRequest request) {
        User user = userRepo.findByEmailIgnoreCase(request.email())
                .orElseThrow(() -> new NotFound(request.email() + " not found"));

        String token = tokenService.generateToken(32);

        user.setPasswordResetToken(token);
        user.setPasswordResetExpiry(Instant.now().plus(15, ChronoUnit.MINUTES));

        userRepo.save(user);

        String resetLink = "https://app.com/workflow/account/reset/password?token=" + token;

        emailService.sendPasswordResetLink(user.getEmail(), resetLink, PasswordEmailType.RESET_PASSWORD);
    }

    @Transactional
    public void resetPassword(String token, ResetPasswordRequest request) {
        User user = userRepo.findByPasswordResetToken(token)
                .orElseThrow(() -> new Unauthorized("Invalid or expired token"));

        if (user.getPasswordResetExpiry().isBefore(Instant.now())) {
            throw new Unauthorized("Token Expired");
        }

        if (!request.newPassword().equals(request.confirmPassword())) {
            throw new BadRequest("Passwords do not match");
        }

        user.setPassword(passwordEncoder.encode(request.newPassword()));
        user.setPasswordResetToken(null);
        user.setPasswordResetExpiry(null);

        userRepo.save(user);
    }
}
