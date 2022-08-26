package com.example.BE.Repos;

import com.example.BE.Models.FishBoats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FishBoatsRepos extends JpaRepository<FishBoats, UUID> {
    Optional<FishBoats> findFishBoatsByFishboatsId(UUID id);

    void deleteFishBoatsByFishboatsId(UUID id);
}
