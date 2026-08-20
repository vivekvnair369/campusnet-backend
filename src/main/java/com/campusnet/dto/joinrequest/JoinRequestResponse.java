package com.campusnet.dto.joinrequest;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JoinRequestResponse {
    private String id;
    private String teamId;
    private String teamName;
    private String applicantId;
    private String applicantName;
    private String message;
    private List<String> requestedSkills;
    private String requestedRole;
    private Integer requestedRoleIndex;
    private String status;
    private String createdAt;
    private String updatedAt;
}
