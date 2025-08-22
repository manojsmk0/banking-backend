package com.example.gakusei.banking_backend.repo;

import com.example.gakusei.banking_backend.model.KycAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KycAuditRepo extends JpaRepository<KycAudit,Long> {

}
