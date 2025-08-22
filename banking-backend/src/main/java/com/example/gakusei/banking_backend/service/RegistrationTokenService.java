package com.example.gakusei.banking_backend.service;

import com.example.gakusei.banking_backend.dto.RegisterResponseDto;
import com.example.gakusei.banking_backend.dto.RegistrationRequestDto;
import com.example.gakusei.banking_backend.repo.RegistrationTokensRepo;

public interface RegistrationTokenService {
    RegisterResponseDto issueRegistrationToken(RegistrationRequestDto registrationRequestDto);
}
