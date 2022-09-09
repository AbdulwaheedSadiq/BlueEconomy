package com.example.BE.Repos;

import com.example.BE.Models.LoanBoat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LoanBoatRepos extends JpaRepository<LoanBoat, UUID> {
    void deleteLoanBoatByLoanBoatId(UUID id);
}
