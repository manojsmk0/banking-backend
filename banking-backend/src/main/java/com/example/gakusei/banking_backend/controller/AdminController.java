package com.example.gakusei.banking_backend.controller;

import com.example.gakusei.banking_backend.dto.RegistrationRequestDto;
import com.example.gakusei.banking_backend.service.RegistrationTokenService;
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
    @PreAuthorize("has_role('ADMIN')")
    @PostMapping("/registration-token")
    public ResponseEntity<?> registrationToken(@RequestBody RegistrationRequestDto requestDto){

        return ResponseEntity.status(HttpStatus.OK).body(registrationTokenService.issueRegistrationToken(requestDto));
    }
}
