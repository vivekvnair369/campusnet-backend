package com.campusnet.dto.user;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private String id;
    private String name;
    private String email;
    private String mobile;
    private String studentId;
    private String institution;
    private String university;
    private String department;
    private String course;
    private String year;
    private String state;
    private String city;
    private boolean verifiedStudent;
    private String avatar;
    private Integer innovationScore;
    private List<String> skills;
    private String bio;
    private String github;
    private String linkedin;
    private String twitter;
    private String leetcode;
    private String instagram;
    private String portfolio;
    private String role;
    private String status;
    private List<String> interests;
}
