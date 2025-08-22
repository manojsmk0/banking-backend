package com.example.gakusei.banking_backend.repo;

import com.example.gakusei.banking_backend.model.RegistrationTokens;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationTokensRepo extends JpaRepository<RegistrationTokens,Long> {
}
