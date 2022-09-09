package com.example.BE.Repos;

import com.example.BE.Models.ERole;
import com.example.BE.Models.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolesRepos  extends JpaRepository<Roles, Long> {
    Optional<Roles> findByName(ERole name);
}
