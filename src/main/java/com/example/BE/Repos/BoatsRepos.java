package com.example.BE.Repos;

import com.example.BE.Models.Boats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface BoatsRepos extends JpaRepository<Boats, UUID> {

    Optional<Boats> findBoatsByBoatId(UUID id);

    void deleteBoatsByBoatId(UUID id);
}
