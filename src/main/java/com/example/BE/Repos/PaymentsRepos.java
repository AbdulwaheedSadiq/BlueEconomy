package com.example.BE.Repos;

import com.example.BE.Models.Payments;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PaymentsRepos extends JpaRepository<Payments, UUID> {
    void deletePaymentsByPaymentsId(UUID id);
}
