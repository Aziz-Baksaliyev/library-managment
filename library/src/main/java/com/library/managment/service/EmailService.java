package com.library.managment.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;


@RequiredArgsConstructor
public class EmailService {

    private final com.library.managment.service.JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String sender;

    public void sendVerificationEmail(
            String email,
            String username,
            String code
    ) {
        com.library.managment.service.SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(sender);
        message.setTo(email);
        message.setSubject("Library System");
        message.setText("""
                Hello %s!

                Your OTP code is: %d
                This Code ends in 5 minutes.
                """.formatted(username, code)
        );

        mailSender.send(message);
    }

    public void sendPasswordResetEmail(
            String email,
            String code
    ) {



    }
}
