package com.insure.backend.user.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insure.backend.user.model.UserProfile;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    Optional<UserProfile> findByExternalId(String externalId);
}