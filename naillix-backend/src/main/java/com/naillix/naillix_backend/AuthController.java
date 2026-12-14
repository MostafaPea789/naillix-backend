package com.naillix.naillix_backend;

import java.security.SecureRandom;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final OtpCodeRepository otpCodeRepository;
    private final SecureRandom random = new SecureRandom();

    public AuthController(OtpCodeRepository otpCodeRepository) {
        this.otpCodeRepository = otpCodeRepository;
    }

    @PostMapping("/request-otp")
    public ResponseEntity<Map<String, Object>> requestOtp(@RequestBody Map<String, String> body) {
        String contact = body.get("contact");
        if (contact == null || contact.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "contact is required"));
        }

        String code = String.format("%06d", random.nextInt(1_000_000));
        OtpCode saved = otpCodeRepository.save(new OtpCode(contact.trim(), code));

        return ResponseEntity.ok(Map.of(
            "id", saved.getId(),
            "contact", saved.getContact(),
            "otpCode", saved.getCode(),
            "message", "OTP generated for prototype testing"
        ));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<Map<String, Object>> verifyOtp(@RequestBody Map<String, String> body) {
        String contact = body.get("contact");
        String code = body.get("code");

        if (contact == null || contact.isBlank() || code == null || code.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("verified", false, "message", "contact and code are required"));
        }

        return otpCodeRepository.findTopByContactAndVerifiedFalseOrderByIdDesc(contact.trim())
            .map(latest -> {
                if (latest.getCode().equals(code.trim())) {
                    latest.setVerified(true);
                    otpCodeRepository.save(latest);
                    return ResponseEntity.ok(Map.<String, Object>of(
                        "verified", true,
                        "contact", latest.getContact(),
                        "message", "OTP verified successfully"
                    ));
                }
                return ResponseEntity.badRequest().body(Map.<String, Object>of(
                    "verified", false,
                    "message", "Invalid OTP code"
                ));
            })
            .orElse(ResponseEntity.badRequest().body(Map.<String, Object>of(
                "verified", false,
                "message", "No pending OTP found for this contact"
            )));
    }
}
