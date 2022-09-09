package com.example.BE.Repos;

import com.example.BE.Models.Login;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LoginRepos extends JpaRepository<Login, UUID> {
    Optional<Login> findByUsername(String username);
    Boolean existsByUsername(String username);
//    Boolean existsByEmail(String email);

    Optional<Login> findLoginByloginId(UUID id);

    @Modifying
    @Query(value = "update user_login set status ='active' where login_id = ?1",nativeQuery = true)
    void Activate(UUID loginId);

    @Modifying
    @Query(value = "update user_login set status ='Inactive' where login_id = ?1",nativeQuery = true)
    void DeActivate(UUID loginId);

    @Transactional
    void deleteLoginByloginId(UUID id);
}
