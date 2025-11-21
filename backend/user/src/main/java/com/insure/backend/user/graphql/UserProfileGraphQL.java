package com.insure.backend.user.graphql;

import com.insure.backend.user.model.UserProfile;
import com.insure.backend.user.service.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class UserProfileGraphQL {

    private final UserProfileService userProfileService;

    @QueryMapping
    public UserProfile me(@AuthenticationPrincipal Jwt jwt) {
        String externalId = jwt.getSubject();
        String email = jwt.getClaimAsString("email");
        String given = jwt.getClaimAsString("given_name");
        String family = jwt.getClaimAsString("family_name");
        return userProfileService.createOrUpdateFromClaims(externalId, email, given, family);
    }

    @QueryMapping
    public UserProfile getUserByExternalId(@Argument String externalId) {
        return userProfileService.getByExternalId(externalId);
    }

    @MutationMapping
    public UserProfile updateUserProfile(@AuthenticationPrincipal Jwt jwt,
            @Argument String firstName,
            @Argument String lastName,
            @Argument String phone,
            @Argument String timezone,
            @Argument String language) {
        String externalId = jwt.getSubject();
        UserProfile profile = userProfileService.getByExternalId(externalId);
        profile.setFirstName(firstName);
        profile.setLastName(lastName);
        profile.setPhone(phone);
        profile.setTimezone(timezone);
        profile.setLanguage(language);
        return userProfileService.save(profile);
    }
}
