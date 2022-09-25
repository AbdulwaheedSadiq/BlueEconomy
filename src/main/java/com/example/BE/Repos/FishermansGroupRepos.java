package com.example.BE.Repos;

import com.example.BE.Models.FishermansGroup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FishermansGroupRepos extends JpaRepository<FishermansGroup, UUID> {

    void deleteFishermansGroupByFishermansGroupId(UUID id);

    Optional<FishermansGroup> findFishermansGroupMembersByfishermansGroupId(UUID id);
}
