package com.example.gakusei.banking_backend.implementation;

import com.example.gakusei.banking_backend.dto.RegisterResponseDto;
import com.example.gakusei.banking_backend.dto.RegistrationRequestDto;
import com.example.gakusei.banking_backend.model.RegistrationTokens;
import com.example.gakusei.banking_backend.repo.RegistrationTokensRepo;
import com.example.gakusei.banking_backend.service.RegistrationTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;

import java.time.LocalDateTime;

import java.util.UUID;

public class RegistrationTokenImplementation implements RegistrationTokenService {

    private final RegistrationTokensRepo registrationTokensRepo;
    @Autowired
    public RegistrationTokenImplementation(RegistrationTokensRepo registrationTokensRepo) {
        this.registrationTokensRepo = registrationTokensRepo;
    }

    @Override
    public RegisterResponseDto issueRegistrationToken(RegistrationRequestDto registrationRequestDto) {
        if (registrationRequestDto == null
                || registrationRequestDto.getPanNumber() == null
                || registrationRequestDto.getAadhaarNumber() == null
                || registrationRequestDto.getValidityDays() == null) {
            throw new IllegalArgumentException("Invalid request: missing PAN, Aadhaar, or token");
        }

        String hashPan = BCrypt.hashpw(registrationRequestDto.getPanNumber(),BCrypt.gensalt());
        String hashAadhaar = BCrypt.hashpw(registrationRequestDto.getAadhaarNumber(),BCrypt.gensalt());

        String token = UUID.randomUUID().toString();
        LocalDateTime createdAt =LocalDateTime.now();
        LocalDateTime expiresAt =createdAt.plusDays(registrationRequestDto.getValidityDays());
        Integer used = 0;

        RegistrationTokens registrationTokens =new RegistrationTokens();
          registrationTokens.setToken(token);
          registrationTokens.setAadhaarHash(hashAadhaar);
          registrationTokens.setPanHash(hashPan);
          registrationTokens.setCreatedAt(createdAt);
          registrationTokens.setExpiresAt(expiresAt);
          registrationTokens.setUsed(used);

          registrationTokensRepo.save(registrationTokens);

          return  new RegisterResponseDto(token,expiresAt);

    }
}
