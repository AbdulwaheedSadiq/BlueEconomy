package com.example.BE.Repos;

import com.example.BE.Models.FishermansGroupMembers;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FishermansGroupMembersRepos extends JpaRepository<FishermansGroupMembers, UUID>{

    void deleteFishermansGroupByGroupMembersId(UUID id);

    Optional<FishermansGroupMembers> findFishermansGroupMembersByGroupMembersId(UUID id);
}