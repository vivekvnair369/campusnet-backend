package com.campusnet.mapper;

import com.campusnet.dto.profile.ProfileResponse;
import com.campusnet.entity.Profile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class ProfileMapper {
    public ProfileResponse toResponse(Profile profile) {
        if (profile == null) return null;
        return ProfileResponse.builder()
                .id(profile.getId())
                .bio(profile.getBio())
                .github(profile.getGithub())
                .linkedin(profile.getLinkedin())
                .twitter(profile.getTwitter())
                .leetcode(profile.getLeetcode())
                .instagram(profile.getInstagram())
                .portfolio(profile.getPortfolio())
                .interests(new ArrayList<>(profile.getInterests()))
                .experience(profile.getExperience())
                .build();
    }
}
