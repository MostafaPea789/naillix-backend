package com.naillix.naillix_backend;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "scans")
public class Scan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String nailLocation;     // e.g. LEFT_THUMB, RIGHT_INDEX
    private String predictedCondition; // e.g. ONYCHOMYCOSIS, PSORIASIS, HEALTHY
    private Double confidenceScore;  // e.g. 92.4
    private String reportSummary;
    private Instant scannedAt;

    public Scan() {
        this.scannedAt = Instant.now();
    }

    public Scan(
        Long userId,
        String nailLocation,
        String predictedCondition,
        Double confidenceScore,
        String reportSummary
    ) {
        this.userId = userId;
        this.nailLocation = nailLocation;
        this.predictedCondition = predictedCondition;
        this.confidenceScore = confidenceScore;
        this.reportSummary = reportSummary;
        this.scannedAt = Instant.now();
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

    public String getNailLocation() {
        return nailLocation;
    }

    public void setNailLocation(String nailLocation) {
        this.nailLocation = nailLocation;
    }

    public String getPredictedCondition() {
        return predictedCondition;
    }

    public void setPredictedCondition(String predictedCondition) {
        this.predictedCondition = predictedCondition;
    }

    public Double getConfidenceScore() {
        return confidenceScore;
    }

    public void setConfidenceScore(Double confidenceScore) {
        this.confidenceScore = confidenceScore;
    }

    public String getReportSummary() {
        return reportSummary;
    }

    public void setReportSummary(String reportSummary) {
        this.reportSummary = reportSummary;
    }

    public Instant getScannedAt() {
        return scannedAt;
    }

    public void setScannedAt(Instant scannedAt) {
        this.scannedAt = scannedAt;
    }
}