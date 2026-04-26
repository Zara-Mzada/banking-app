package com.authservice.dao.repository;

import com.authservice.dao.entity.UserCredential;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserCredentialsRepository extends JpaRepository<UserCredential, UUID> {
    Optional<UserCredential> findByUsername(String username);

    boolean existsByUsername(String username);
}
