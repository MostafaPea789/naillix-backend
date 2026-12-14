package com.naillix.naillix_backend;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "consultations")
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long scanId;           // Optional: links to a nail scan report
    private String doctorName;     // e.g. Dr. Salma Hassan
    private String scheduledFor;   // e.g. 2026-12-18 14:30
    private String status;         // e.g. PENDING, CONFIRMED, COMPLETED
    private String notes;
    private Instant createdAt;

    public Consultation() {
        this.status = "PENDING";
        this.createdAt = Instant.now();
    }

    public Consultation(
        Long userId,
        Long scanId,
        String doctorName,
        String scheduledFor,
        String status,
        String notes
    ) {
        this.userId = userId;
        this.scanId = scanId;
        this.doctorName = doctorName;
        this.scheduledFor = scheduledFor;
        this.status = (status != null && !status.isBlank()) ? status : "PENDING";
        this.notes = notes;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getScanId() {
        return scanId;
    }

    public void setScanId(Long scanId) {
        this.scanId = scanId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getScheduledFor() {
        return scheduledFor;
    }

    public void setScheduledFor(String scheduledFor) {
        this.scheduledFor = scheduledFor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}