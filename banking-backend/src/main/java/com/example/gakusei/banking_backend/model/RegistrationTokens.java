package com.example.gakusei.banking_backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "REGISTRATION_TOKENS")
public class RegistrationTokens {
    @Id
    private Long id;

    @NotNull
    @Column(name = "TOKEN", unique = true)
    private String token;

    @NotNull
    @Column(name = "PAN_HASH")
    private String panHash;

    @NotNull
    @Column(name = "AADHAAR_HASH")
    private String aadhaarHash;

    @NotNull
    @Column(name = "EXPIRES_AT")
    private LocalDateTime expiresAt;

    @Column(name = "USED")
    private Integer used; // 0 or 1

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    public RegistrationTokens() {
    }

    public RegistrationTokens(Long id, String token, String panHash, String aadhaarHash, LocalDateTime expiresAt, Integer used, LocalDateTime createdAt) {
        this.id = id;
        this.token = token;
        this.panHash = panHash;
        this.aadhaarHash = aadhaarHash;
        this.expiresAt = expiresAt;
        this.used = used;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getPanHash() {
        return panHash;
    }

    public void setPanHash(String panHash) {
        this.panHash = panHash;
    }

    public String getAadhaarHash() {
        return aadhaarHash;
    }

    public void setAadhaarHash(String aadhaarHash) {
        this.aadhaarHash = aadhaarHash;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public Integer getUsed() {
        return used;
    }

    public void setUsed(Integer used) {
        this.used = used;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
