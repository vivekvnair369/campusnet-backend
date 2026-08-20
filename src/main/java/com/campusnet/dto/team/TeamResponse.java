package com.campusnet.dto.team;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamResponse {
    private String id;
    private String name;
    private String projectId;
    private String projectName;
    private String domain;
    private String leaderId;
    private String leaderName;
    private List<TeamMemberResponse> members;
    private Integer maxMembers;
    private List<RequiredRoleResponse> requiredRoles;
    private String status;
    private String createdAt;
    private String eventId;
    private String eventTitle;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class RequiredRoleResponse {
        private String role;
        private String departmentHint;
        private boolean filled;
        private String filledBy;
    }
}
