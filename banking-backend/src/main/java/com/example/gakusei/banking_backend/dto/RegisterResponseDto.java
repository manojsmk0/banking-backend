package com.example.gakusei.banking_backend.dto;

import java.time.LocalDateTime;

public class RegisterResponseDto {
    private String RegistrationToken ;
    private LocalDateTime expiresAt;

    public RegisterResponseDto() {
    }

    public RegisterResponseDto(String registrationToken, LocalDateTime expiresAt) {
        RegistrationToken = registrationToken;
        this.expiresAt = expiresAt;
    }

    public String getRegistrationToken() {
        return RegistrationToken;
    }

    public void setRegistrationToken(String registrationToken) {
        RegistrationToken = registrationToken;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }
}
