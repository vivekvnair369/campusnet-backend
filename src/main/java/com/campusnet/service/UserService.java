package com.campusnet.service;

import com.campusnet.dto.profile.UpdateProfileRequest;
import com.campusnet.dto.user.UserResponse;
import com.campusnet.entity.Profile;
import com.campusnet.entity.Skill;
import com.campusnet.entity.User;
import com.campusnet.exception.ResourceNotFoundException;
import com.campusnet.mapper.UserMapper;
import com.campusnet.repository.ProfileRepository;
import com.campusnet.repository.SkillRepository;
import com.campusnet.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final SkillRepository skillRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, ProfileRepository profileRepository,
                       SkillRepository skillRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.skillRepository = skillRepository;
        this.userMapper = userMapper;
    }

    public UserResponse getUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return userMapper.toResponse(user);
    }

    public UserResponse getCurrentUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        return userMapper.toResponse(user);
    }

    @Transactional
    public UserResponse updateCurrentUserProfile(String email, UpdateProfileRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        if (request.getName() != null) user.setName(request.getName());
        if (request.getMobile() != null) user.setMobile(request.getMobile());
        if (request.getStudentId() != null) user.setStudentId(request.getStudentId());
        if (request.getInstitution() != null) user.setInstitution(request.getInstitution());
        if (request.getUniversity() != null) user.setUniversity(request.getUniversity());
        if (request.getDepartment() != null) user.setDepartment(request.getDepartment());
        if (request.getCourse() != null) user.setCourse(request.getCourse());
        if (request.getYear() != null) user.setYear(request.getYear());
        if (request.getState() != null) user.setState(request.getState());
        if (request.getCity() != null) user.setCity(request.getCity());
        if (request.getAvatar() != null) user.setAvatar(request.getAvatar());

        Profile profile = user.getProfile();
        if (profile == null) {
            profile = Profile.builder().user(user).build();
            user.setProfile(profile);
        }

        if (request.getBio() != null) profile.setBio(request.getBio());
        if (request.getGithub() != null) profile.setGithub(request.getGithub());
        if (request.getLinkedin() != null) profile.setLinkedin(request.getLinkedin());
        if (request.getTwitter() != null) profile.setTwitter(request.getTwitter());
        if (request.getLeetcode() != null) profile.setLeetcode(request.getLeetcode());
        if (request.getInstagram() != null) profile.setInstagram(request.getInstagram());
        if (request.getPortfolio() != null) profile.setPortfolio(request.getPortfolio());
        if (request.getInterests() != null) {
            profile.setInterests(new ArrayList<>(request.getInterests()));
        }

        if (request.getSkills() != null) {
            List<Skill> newSkills = new ArrayList<>();
            for (String skillName : request.getSkills()) {
                Skill skill = skillRepository.findByName(skillName)
                        .orElseGet(() -> skillRepository.save(Skill.builder().name(skillName).build()));
                newSkills.add(skill);
            }
            user.setSkills(newSkills);
        }

        userRepository.save(user);
        return userMapper.toResponse(user);
    }
}
