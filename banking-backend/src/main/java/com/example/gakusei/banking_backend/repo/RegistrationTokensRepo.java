package com.example.gakusei.banking_backend.repo;

import com.example.gakusei.banking_backend.model.RegistrationTokens;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistrationTokensRepo extends JpaRepository<RegistrationTokens,Long> {
    boolean existsByPanAndAadhaar(String hashPan , String hashAadhaar);
}
