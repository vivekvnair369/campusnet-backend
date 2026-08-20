package com.campusnet.dto.profile;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileResponse {
    private String id;
    private String bio;
    private String github;
    private String linkedin;
    private String twitter;
    private String leetcode;
    private String instagram;
    private String portfolio;
    private List<String> interests;
    private String experience;
}
