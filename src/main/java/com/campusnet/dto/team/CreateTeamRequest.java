package com.campusnet.dto.team;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateTeamRequest {
    @NotBlank(message = "Team name is required")
    private String name;

    private String projectName;
    private String domain;
    private String eventId;
    private Integer maxMembers;
    private List<RequiredRoleDto> requiredRoles;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class RequiredRoleDto {
        private String role;
        private String departmentHint;
    }
}
