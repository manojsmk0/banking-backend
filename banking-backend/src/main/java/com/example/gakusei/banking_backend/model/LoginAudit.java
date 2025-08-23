package com.example.gakusei.banking_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
@Entity
@Table(name = "LOGIN_AUDIT")
public class LoginAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "login_audit_gen")
    @SequenceGenerator(name = "login_audit_gen", sequenceName = "login_audit_seq", allocationSize = 1)
    private Long id;

    @NotNull
    @Column(name = "KEYCLOAK_USER_ID")
    private String keyCloakUserId;

    @Column(name = "IP_ADDRESS")
    private String ipAddress;

    @Column(name = "USER_AGENT")
    private String userAgent;

    @Column(name = "RESULT")
    private String result; // Could also be an enum: SUCCESS, FAIL, LOCKED

    @Column(name = "ATTEMPTED_AT")
    private LocalDateTime attemptedAt;

    public LoginAudit() {
    }

    public LoginAudit(Long id, String keyCloakUserId, String ipAddress, String userAgent, String result, LocalDateTime attemptedAt) {
        this.id = id;
        this.keyCloakUserId = keyCloakUserId;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.result = result;
        this.attemptedAt = attemptedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getKeyCloakUserId() {
        return keyCloakUserId;
    }

    public void setKeyCloakUserId(String keyCloakUserId) {
        this.keyCloakUserId = keyCloakUserId;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public LocalDateTime getAttemptedAt() {
        return attemptedAt;
    }

    public void setAttemptedAt(LocalDateTime attemptedAt) {
        this.attemptedAt = attemptedAt;
    }
}
