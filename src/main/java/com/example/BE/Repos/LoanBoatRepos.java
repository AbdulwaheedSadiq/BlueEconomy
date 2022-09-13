package com.example.BE.Repos;

import com.example.BE.Models.Boats;
import com.example.BE.Models.LoanBoat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface LoanBoatRepos extends JpaRepository<LoanBoat, UUID> {
    void deleteLoanBoatByLoanBoatId(UUID id);

    @Query(value = "SELECT group_location FROM public.be_fishermans_group where fishermans_group_id = ?1",nativeQuery = true)
    String findLocation(UUID id);
    @Query(value = "SELECT boat_length FROM be_boats where boat_id = ?1",nativeQuery = true)
    String findMeter(UUID id);

    @Query(value = "SELECT my_number FROM be_loan_boat order by my_number desc limit 1;", nativeQuery = true)
    Integer lastNumber();
}
