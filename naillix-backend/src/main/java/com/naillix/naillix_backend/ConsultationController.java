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
@RequestMapping("/api/consultations")
public class ConsultationController {

    private final ConsultationRepository consultationRepository;

    public ConsultationController(ConsultationRepository consultationRepository) {
        this.consultationRepository = consultationRepository;
    }

    @GetMapping
    public List<Consultation> getConsultations(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return consultationRepository.findByUserId(userId);
        }
        return consultationRepository.findAll();
    }

    @PostMapping
    public Consultation createConsultation(@RequestBody Consultation consultation) {
        if (consultation.getStatus() == null || consultation.getStatus().isBlank()) {
            consultation.setStatus("PENDING");
        }
        return consultationRepository.save(consultation);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Consultation> updateStatus(
        @PathVariable Long id,
        @RequestBody Map<String, String> body
    ) {
        String newStatus = body.get("status");
        if (newStatus == null || newStatus.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return consultationRepository.findById(id)
            .map(existing -> {
                existing.setStatus(newStatus);
                return ResponseEntity.ok(consultationRepository.save(existing));
            })
            .orElse(ResponseEntity.notFound().build());
    }
}