package com.insure.backend.user.service;

import com.insure.backend.user.model.UserProfile;
import com.insure.backend.user.repo.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class UserProfileService {
    private final UserProfileRepository repo;

    public UserProfile getByExternalId(String externalId) {
        return repo.findByExternalId(externalId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    public UserProfile createOrUpdateFromClaims(String externalId, String email, String firstName, String lastName) {
        UserProfile profile = repo.findByExternalId(externalId)
                .orElse(UserProfile.builder()
                        .externalId(externalId)
                        .createdAt(Instant.now())
                        .build());
        profile.setEmail(email);
        profile.setFirstName(firstName);
        profile.setLastName(lastName);
        profile.setUpdatedAt(Instant.now());
        return repo.save(profile);
    }

    public UserProfile save(UserProfile profile) {
        profile.setUpdatedAt(Instant.now());
        return repo.save(profile);
    }
}
