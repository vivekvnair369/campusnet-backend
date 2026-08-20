package com.campusnet.mapper;

import com.campusnet.dto.user.UserResponse;
import com.campusnet.entity.Skill;
import com.campusnet.entity.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;

@Component
public class UserMapper {
    public UserResponse toResponse(User user) {
        if (user == null) return null;
        
        UserResponse.UserResponseBuilder builder = UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .studentId(user.getStudentId())
                .institution(user.getInstitution())
                .university(user.getUniversity())
                .department(user.getDepartment())
                .course(user.getCourse())
                .year(user.getYear())
                .state(user.getState())
                .city(user.getCity())
                .verifiedStudent(user.isVerifiedStudent())
                .avatar(user.getAvatar())
                .innovationScore(user.getInnovationScore())
                .role(user.getRole().name().toLowerCase())
                .status(user.getStatus())
                .skills(user.getSkills().stream().map(Skill::getName).collect(Collectors.toList()));

        if (user.getProfile() != null) {
            builder.bio(user.getProfile().getBio())
                    .github(user.getProfile().getGithub())
                    .linkedin(user.getProfile().getLinkedin())
                    .twitter(user.getProfile().getTwitter())
                    .leetcode(user.getProfile().getLeetcode())
                    .instagram(user.getProfile().getInstagram())
                    .portfolio(user.getProfile().getPortfolio())
                    .interests(new ArrayList<>(user.getProfile().getInterests()));
        } else {
            builder.interests(Collections.emptyList());
        }

        return builder.build();
    }
}
