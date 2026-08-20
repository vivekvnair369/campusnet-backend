package com.campusnet.service;

import com.campusnet.dto.profile.ProfileResponse;
import com.campusnet.dto.profile.UpdateProfileRequest;
import com.campusnet.entity.Profile;
import com.campusnet.exception.ResourceNotFoundException;
import com.campusnet.mapper.ProfileMapper;
import com.campusnet.repository.ProfileRepository;
import com.campusnet.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;
    private final ProfileMapper profileMapper;

    public ProfileService(ProfileRepository profileRepository, UserRepository userRepository, ProfileMapper profileMapper) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
        this.profileMapper = profileMapper;
    }

    public ProfileResponse getProfileByUserId(String userId) {
        Profile profile = profileRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found for user: " + userId));
        return profileMapper.toResponse(profile);
    }

    @Transactional
    public ProfileResponse updateProfile(String userId, UpdateProfileRequest request) {
        Profile profile = profileRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found for user: " + userId));

        if (request.getBio() != null) profile.setBio(request.getBio());
        if (request.getGithub() != null) profile.setGithub(request.getGithub());
        if (request.getLinkedin() != null) profile.setLinkedin(request.getLinkedin());
        if (request.getTwitter() != null) profile.setTwitter(request.getTwitter());
        if (request.getLeetcode() != null) profile.setLeetcode(request.getLeetcode());
        if (request.getInstagram() != null) profile.setInstagram(request.getInstagram());
        if (request.getPortfolio() != null) profile.setPortfolio(request.getPortfolio());
        if (request.getInterests() != null) {
            profile.getInterests().clear();
            profile.getInterests().addAll(request.getInterests());
        }

        Profile savedProfile = profileRepository.save(profile);
        return profileMapper.toResponse(savedProfile);
    }
}
