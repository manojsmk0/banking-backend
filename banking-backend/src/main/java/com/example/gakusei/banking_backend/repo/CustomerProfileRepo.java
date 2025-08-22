package com.example.gakusei.banking_backend.repo;

import com.example.gakusei.banking_backend.model.CustomerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerProfileRepo extends JpaRepository<CustomerProfile,Long> {
}
