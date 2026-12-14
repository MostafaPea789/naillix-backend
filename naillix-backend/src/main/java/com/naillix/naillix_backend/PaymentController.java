package com.naillix.naillix_backend;

import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;

    public PaymentController(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @GetMapping
    public List<Payment> getPayments(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return paymentRepository.findByUserId(userId);
        }
        return paymentRepository.findAll();
    }

    @PostMapping
    public Payment createPayment(@RequestBody Payment payment) {
        if (payment.getCurrency() == null || payment.getCurrency().isBlank()) {
            payment.setCurrency("EGP");
        }
        if (payment.getStatus() == null || payment.getStatus().isBlank()) {
            payment.setStatus("PENDING");
        }
        return paymentRepository.save(payment);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Payment> updateStatus(
        @PathVariable Long id,
        @RequestBody Map<String, String> body
    ) {
        String newStatus = body.get("status");
        if (newStatus == null || newStatus.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return paymentRepository.findById(id)
            .map(existing -> {
                existing.setStatus(newStatus);
                return ResponseEntity.ok(paymentRepository.save(existing));
            })
            .orElse(ResponseEntity.notFound().build());
    }
}