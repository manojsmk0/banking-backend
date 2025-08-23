package com.example.gakusei.banking_backend.controller;

import com.example.gakusei.banking_backend.dto.RegisterResponseDto;
import com.example.gakusei.banking_backend.dto.RegistrationRequestDto;
import com.example.gakusei.banking_backend.service.RegistrationTokenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final RegistrationTokenService registrationTokenService;

    public AdminController(RegistrationTokenService registrationTokenService) {
        this.registrationTokenService = registrationTokenService;
    }



    @PostMapping("/registration-token")
    public ResponseEntity<RegisterResponseDto> registrationToken(@Valid @RequestBody RegistrationRequestDto requestDto){

        return ResponseEntity.status(HttpStatus.CREATED).body(registrationTokenService.issueRegistrationToken(requestDto));
    }
}
