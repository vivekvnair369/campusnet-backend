package com.campusnet.controller;

import com.campusnet.dto.profile.ProfileResponse;
import com.campusnet.dto.profile.UpdateProfileRequest;
import com.campusnet.entity.User;
import com.campusnet.exception.ResourceNotFoundException;
import com.campusnet.repository.UserRepository;
import com.campusnet.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class ProfileController {

    private final ProfileService profileService;
    private final UserRepository userRepository;

    public ProfileController(ProfileService profileService, UserRepository userRepository) {
        this.profileService = profileService;
        this.userRepository = userRepository;
    }

    @GetMapping("/{id}/profile")
    public ResponseEntity<ProfileResponse> getProfileByUserId(@PathVariable String id) {
        return ResponseEntity.ok(profileService.getProfileByUserId(id));
    }

    @PutMapping("/me/profile")
    public ResponseEntity<ProfileResponse> updateMyProfile(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody UpdateProfileRequest request) {
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return ResponseEntity.ok(profileService.updateProfile(user.getId(), request));
    }
}
