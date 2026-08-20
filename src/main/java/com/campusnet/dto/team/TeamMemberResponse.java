package com.campusnet.dto.team;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamMemberResponse {
    private String userId;
    private String name;
    private String department;
    private String college;
    private String role;
    private String avatar;
    private boolean verified;
    private Boolean isLeader;
    private String studentId;
    private String email;
    private String mobile;
}
