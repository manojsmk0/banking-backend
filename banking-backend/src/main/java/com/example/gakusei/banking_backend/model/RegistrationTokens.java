package com.example.gakusei.banking_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "REGISTRATION_TOKENS")
public class RegistrationTokens {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "registration_tokens_gen")
    @SequenceGenerator(name = "registration_tokens_gen", sequenceName = "registration_tokens_seq", allocationSize = 1)
    private Long id;

    @NotNull
    @Column(name = "TOKEN", unique = true)
    private String token;

    @NotNull
    @Column(name = "PAN")
    private String pan;

    @NotNull
    @Column(name = "AADHAAR")
    private String aadhaar;

    @NotNull
    @Column(name = "EXPIRES_AT")
    private LocalDateTime expiresAt;

    @Column(name = "USED")
    private Integer used; // 0 or 1

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    public RegistrationTokens() {
    }

    public RegistrationTokens(Long id, String token, String panHash, String aadhaar, LocalDateTime expiresAt, Integer used, LocalDateTime createdAt) {
        this.id = id;
        this.token = token;
        this.pan = panHash;
        this.aadhaar = aadhaar;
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

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getAadhaar() {
        return aadhaar;
    }

    public void setAadhaar(String aadhaar) {
        this.aadhaar = aadhaar;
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
