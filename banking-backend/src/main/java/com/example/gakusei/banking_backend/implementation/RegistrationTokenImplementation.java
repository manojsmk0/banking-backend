package com.example.gakusei.banking_backend.implementation;

import com.example.gakusei.banking_backend.dto.RegisterResponseDto;
import com.example.gakusei.banking_backend.dto.RegistrationRequestDto;
import com.example.gakusei.banking_backend.helperutil.AesUtil;
import com.example.gakusei.banking_backend.helperutil.BCryptUtil;
import com.example.gakusei.banking_backend.model.RegistrationTokens;
import com.example.gakusei.banking_backend.repo.RegistrationTokensRepo;
import com.example.gakusei.banking_backend.service.RegistrationTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import java.util.UUID;
@Service
public class RegistrationTokenImplementation implements RegistrationTokenService {

    private final RegistrationTokensRepo registrationTokensRepo;
    private final BCryptUtil bCryptUtil;
    private final AesUtil aesUtil;

    @Autowired
    public RegistrationTokenImplementation(RegistrationTokensRepo registrationTokensRepo, BCryptUtil bCryptUtil, AesUtil aesUtil) {
        this.registrationTokensRepo = registrationTokensRepo;
        this.bCryptUtil = bCryptUtil;
        this.aesUtil = aesUtil;
    }



    @Override
    public RegisterResponseDto issueRegistrationToken(RegistrationRequestDto registrationRequestDto) {


        String token = UUID.randomUUID().toString();
        String hashedToken = bCryptUtil.hashToken(token);

        String encryptedAadhaar = aesUtil.encrypt(registrationRequestDto.getAadhaarNumber());
        String encryptedPan = aesUtil.encrypt(registrationRequestDto.getPanNumber());
        LocalDateTime createdAt =LocalDateTime.now();
        LocalDateTime expiresAt =createdAt.plusDays(registrationRequestDto.getValidityDays());
        Integer used = 0;

        if (registrationTokensRepo.existsByPanAndAadhaar(encryptedPan, encryptedAadhaar)) {
            throw new RuntimeException("User already exists with this PAN and Aadhaar");
        }

        RegistrationTokens registrationTokens =new RegistrationTokens();
          registrationTokens.setToken(hashedToken);
          registrationTokens.setAadhaar(encryptedAadhaar);
          registrationTokens.setPan(encryptedPan);
          registrationTokens.setCreatedAt(createdAt);
          registrationTokens.setExpiresAt(expiresAt);
          registrationTokens.setUsed(used);

          registrationTokensRepo.save(registrationTokens);

          return  new RegisterResponseDto(token,expiresAt);

    }
}
