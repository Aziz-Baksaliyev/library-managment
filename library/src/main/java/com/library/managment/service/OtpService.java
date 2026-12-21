package com.library.managment.service;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.HexFormat;
import java.util.Locale;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import com.library.managment.model.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final EmailVerificationTokenRepository tokenRepository;

    private final SecureRandom secureRandom = new SecureRandom();

    @Value("${otp.expiration}")
    private long expiration;

    @Value("${otp.resend-delay}")
    private long resendDelay;

    @Value("${otp.max-attempts}")
    private int maxAttempts;

    @Value("${otp.secret}")
    private String otpSecret;

    @Transactional
    public void createAndSendOtp(User user) {

        Instant now = Instant.now();

        EmailVerificationToken token = tokenRepository.findByUser_Id(user.getId())
                .orElseGet(EmailVerificationToken::new);

        String code = generateOtp();

        token.setUser(user);
        token.setCodeHash(
                hashOtp(user.getId(), code)
        );
        token.setCreateAt(now);
        token.setExpiryDate(now.plusMillis(expiration));
    }

    private String generateOtp() {
        int number = secureRandom.nextInt(1_000_000);
        return String.format(Locale.ROOT, "%06d", number);
    }

    private String hashOtp(Long userId, String code) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");

            SecretKeySpec key = new SecretKeySpec(
                    otpSecret.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256"
            );

            mac.init(key);
            String value = userId + ":" + code; // 5:767676

            byte[] hash = mac.doFinal(
                    value.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new IllegalStateException(
                    "OTP hashing failed",
                    e
            );
        }
    }
}