package com.campusnet.dto.profile;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateProfileRequest {
    private String name;
    private String mobile;
    private String studentId;
    private String institution;
    private String university;
    private String department;
    private String course;
    private String year;
    private String state;
    private String city;
    private String avatar;
    private String bio;
    private String github;
    private String linkedin;
    private String twitter;
    private String leetcode;
    private String instagram;
    private String portfolio;
    private List<String> interests;
    private List<String> skills;
}
