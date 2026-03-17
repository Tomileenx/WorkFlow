package com.workflow.demo.email;

import com.workflow.demo.config.BrevoProperties;
import com.workflow.demo.enumFolder.PasswordEmailType;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@AllArgsConstructor
public class EmailService {
    private final JavaMailSender javaMailSender;

//    public void sendPasswordResetToken(String to, String subject, String body) {
//        SimpleMailMessage message = new SimpleMailMessage();
//        message.setTo(to);
//        message.setSubject(subject);
//        message.setText(body);
//        javaMailSender.send(message);
//    }

    public void sendPasswordResetLink(String toEmail, String requestLink, PasswordEmailType type) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);

        if (type == PasswordEmailType.CREATE_PASSWORD) {
            message.setSubject("Create your password");

            message.setText(
                    "Click the link below to create your password:\n\n"
                            + requestLink
            );
        } else {
            message.setSubject("Reset your password");

            message.setText(
                    "Click the link below to reset your password:\n\n"
                            + requestLink
            );
        }

        javaMailSender.send(message);
    }



//    private final WebClient webClient;
//
//    private final BrevoProperties brevoProperties;
//
//    public void sendPasswordResetToken(String to, String subject, String body) {
//        Objects.requireNonNull(to, "Recipient email cannot be null");
//        Objects.requireNonNull(brevoProperties.getSenderEmail(), "Sender email cannot be null");
//        Objects.requireNonNull(brevoProperties.getSenderName(), "Sender name cannot be null");
//
//
//        webClient.post()
//                .header("api-key", brevoProperties.getApiKey())
//                .contentType(MediaType.APPLICATION_JSON)
//                .bodyValue(Map.of(
//                        "sender", Map.of(
//                                "name", brevoProperties.getSenderName(),
//                                "email", brevoProperties.getSenderEmail()
//                        ),
//                        "to", List.of(Map.of("email", to)),
//                        "subject", subject,
//                        "textContent", body
//                ))
//                .retrieve()
//                .bodyToMono(String.class)
//                .block();
//    }
//
//    public void sendTemporaryPassword(String to, String tempPassword) {
//        String body = "Your Temporary Password is: " + tempPassword + "\nPlease change it after logging in";
//        sendPasswordResetToken(to, "Your Temporary Password", body);
//    }
}
