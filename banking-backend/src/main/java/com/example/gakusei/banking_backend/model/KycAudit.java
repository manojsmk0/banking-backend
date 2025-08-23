package com.example.gakusei.banking_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "KYC_AUDIT")
public class KycAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "kyc_audit_gen")
    @SequenceGenerator(name = "kyc_audit_gen", sequenceName = "kyc_audit_seq", allocationSize = 1)
    private Long id;

    @NotNull
    @Column(name = "KEYCLOAK_USER_ID")
    private String keyCloakUserId;

    @NotNull
    @Column(name = "PAN_REDACTED")
    private String panRedacted;

    @NotNull
    @Column(name = "AADHAAR_REDACTED")
    private String aadhaarRedacted;

    @NotNull
    @Column(name = "RESULT")
    @Enumerated(EnumType.STRING)
    private Result result;

    @Column(name = "REASON")
    private String reason;

    @Column(name = "PERFORMED_AT")
    private LocalDateTime performedAt;

    public KycAudit() {
    }

    public KycAudit(Long id, String keyCloakUserId, String panRedacted, String aadhaarRedacted, Result result, String reason, LocalDateTime performedAt) {
        this.id = id;
        this.keyCloakUserId = keyCloakUserId;
        this.panRedacted = panRedacted;
        this.aadhaarRedacted = aadhaarRedacted;
        this.result = result;
        this.reason = reason;
        this.performedAt = performedAt;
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

    public String getPanRedacted() {
        return panRedacted;
    }

    public void setPanRedacted(String panRedacted) {
        this.panRedacted = panRedacted;
    }

    public String getAadhaarRedacted() {
        return aadhaarRedacted;
    }

    public void setAadhaarRedacted(String aadhaarRedacted) {
        this.aadhaarRedacted = aadhaarRedacted;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getPerformedAt() {
        return performedAt;
    }

    public void setPerformedAt(LocalDateTime performedAt) {
        this.performedAt = performedAt;
    }
}
