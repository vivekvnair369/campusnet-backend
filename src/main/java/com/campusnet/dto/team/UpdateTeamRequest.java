package com.campusnet.dto.team;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateTeamRequest {
    private String name;
    private String projectName;
    private String domain;
    private String status;
    private List<CreateTeamRequest.RequiredRoleDto> requiredRoles;
}
