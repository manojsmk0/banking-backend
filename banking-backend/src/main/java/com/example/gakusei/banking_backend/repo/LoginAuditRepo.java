package com.example.gakusei.banking_backend.repo;

import com.example.gakusei.banking_backend.model.LoginAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginAuditRepo extends JpaRepository<LoginAudit,Long> {
}
