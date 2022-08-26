package com.example.BE.Repos;

import com.example.BE.Models.Suppliers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface SuppliersRepos extends JpaRepository<Suppliers, UUID> {
    Optional<Suppliers> findSuppliersBySupplierId(UUID id);


    void deleteFishBoatsBySupplierId(UUID id);
}
