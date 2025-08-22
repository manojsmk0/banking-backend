package com.example.gakusei.banking_backend.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;

@Entity
@Table(name = "CUSTOMER_PROFILE")
public class CustomerProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "customer_profile_gen")
    @SequenceGenerator(name = "customer_profile_gen", sequenceName = "customer_profile_seq", allocationSize = 1)
    private Long id;
    private String name;
    private String email;   
    private String phoneNumber;
    private String address;
    private String keyCloakUserId;
    private LocalDateTime createdAt;
    public CustomerProfile() {
    }
    public CustomerProfile(Long id, String name, String email, String phoneNumber, String address,
            String keyCloakUserId, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.keyCloakUserId = keyCloakUserId;
        this.createdAt = createdAt;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getKeyCloakUserId() {
        return keyCloakUserId;
    }
    public void setKeyCloakUserId(String keyCloakUserId) {
        this.keyCloakUserId = keyCloakUserId;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    
    
}
