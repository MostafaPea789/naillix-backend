package com.naillix.naillix_backend;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long consultationId; // Optional: links to a doctor consultation
    private Double amount;         // e.g. 250.00
    private String currency;       // e.g. EGP, USD
    private String method;         // e.g. CARD, WALLET, CASH
    private String status;         // e.g. PENDING, PAID, FAILED
    private Instant createdAt;

    public Payment() {
        this.currency = "EGP";
        this.status = "PENDING";
        this.createdAt = Instant.now();
    }

    public Payment(
        Long userId,
        Long consultationId,
        Double amount,
        String currency,
        String method,
        String status
    ) {
        this.userId = userId;
        this.consultationId = consultationId;
        this.amount = amount;
        this.currency = (currency != null && !currency.isBlank()) ? currency : "EGP";
        this.method = method;
        this.status = (status != null && !status.isBlank()) ? status : "PENDING";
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

    public Long getConsultationId() {
        return consultationId;
    }

    public void setConsultationId(Long consultationId) {
        this.consultationId = consultationId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}