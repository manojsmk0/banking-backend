package com.example.gakusei.banking_backend.dto;


public class RegistrationRequestDto {
    private String panNumber;
    private String aadhaarNumber;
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
