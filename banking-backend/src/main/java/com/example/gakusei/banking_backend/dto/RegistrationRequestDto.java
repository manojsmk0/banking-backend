package com.example.gakusei.banking_backend.dto;


import jakarta.validation.constraints.*;

public class RegistrationRequestDto {
    @NotBlank(message = "PAN is required")
    @Pattern(regexp = "[A-Z]{5}[0-9]{4}[A-Z]{1}", message = "Invalid PAN format")
    private String panNumber;

    @NotBlank(message = "Aadhaar is required")
    @Pattern(regexp = "\\d{12}", message = "Aadhaar must be 12 digits")
    private String aadhaarNumber;
    @NotNull
    @Min(1) @Max(365)
    private Integer validityDays;

    public RegistrationRequestDto() {
    }

    public RegistrationRequestDto(String panNumber, String aadhaarNumber, Integer validityDays) {
        this.panNumber = panNumber;
        this.aadhaarNumber = aadhaarNumber;
        this.validityDays = validityDays;
    }

    public String getPanNumber() {
        return panNumber;
    }

    public void setPanNumber(String panNumber) {
        this.panNumber = panNumber;
    }

    public String getAadhaarNumber() {
        return aadhaarNumber;
    }

    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }

    public Integer getValidityDays() {
        return validityDays;
    }

    public void setValidityDays(Integer validityDays) {
        this.validityDays = validityDays;
    }
}
