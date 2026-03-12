package com.workflow.demo.auth;

import com.workflow.demo.user.UserRepo;
import com.workflow.demo.user.User;
import com.workflow.demo.email.EmailService;
import com.workflow.demo.exception.InvalidPasswordReset;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@AllArgsConstructor
public class PasswordResetService {
    private final UserRepo userRepo;
    private final PasswordResetTokenRepo passwordTokenRepo;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Transactional
    public void forgotPassword(ForgotPasswordRequest request) {
        userRepo.findByEmailIgnoreCase(request.email()).ifPresent(user -> {
            passwordTokenRepo.deleteByUser(user);

            String token = UUID.randomUUID().toString();

            PasswordResetToken resetToken = new PasswordResetToken();

            resetToken.setToken(token);
            resetToken.setUser(user);
            resetToken.setExpiresAt(
                    Instant.now().plus(15, ChronoUnit.HOURS)
            );

            passwordTokenRepo.save(resetToken);

            String resetLink = "https://hms.com/reset-password?token=" + token;

            emailService.sendPasswordResetToken(
                    user.getEmail(),
                    "Password Reset",
                    "Click the link below to reset your password:\n" + resetLink
            );
        });
    }

    @Transactional
    public void resetPassword(String token, String newPassword) {
        PasswordResetToken resetToken = passwordTokenRepo.findValidToken(token)
                .orElseThrow(() -> new InvalidPasswordReset("Invalid or expired password reset token"));

        User user = resetToken.getUser();

        user.setPassword(passwordEncoder.encode(newPassword));

        userRepo.save(user);
        passwordTokenRepo.delete(resetToken);
    }
}
