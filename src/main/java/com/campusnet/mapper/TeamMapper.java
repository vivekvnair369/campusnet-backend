package com.campusnet.mapper;

import com.campusnet.dto.team.TeamMemberResponse;
import com.campusnet.dto.team.TeamResponse;
import com.campusnet.entity.Team;
import com.campusnet.entity.TeamMember;
import com.campusnet.entity.User;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class TeamMapper {
    public TeamResponse toResponse(Team team) {
        if (team == null) return null;

        List<TeamMemberResponse> memberResponses = team.getMembers().stream()
                .map(this::toMemberResponse)
                .collect(Collectors.toList());

        List<TeamResponse.RequiredRoleResponse> roleResponses = team.getRequiredRoles().stream()
                .map(rr -> TeamResponse.RequiredRoleResponse.builder()
                        .role(rr.getRole())
                        .departmentHint(rr.getDepartmentHint())
                        .filled(rr.isFilled())
                        .filledBy(rr.getFilledBy())
                        .build())
                .collect(Collectors.toList());

        return TeamResponse.builder()
                .id(team.getId())
                .name(team.getName())
                .projectId(team.getProjectId())
                .projectName(team.getProjectName())
                .domain(team.getDomain())
                .leaderId(team.getLeader().getId())
                .leaderName(team.getLeader().getName())
                .members(memberResponses)
                .maxMembers(team.getMaxMembers())
                .requiredRoles(roleResponses)
                .status(team.getStatus())
                .createdAt(team.getCreatedAt() != null ? team.getCreatedAt().format(DateTimeFormatter.ISO_DATE_TIME) : null)
                .eventId(team.getEvent() != null ? team.getEvent().getId() : null)
                .eventTitle(team.getEvent() != null ? team.getEvent().getTitle() : null)
                .build();
    }

    public TeamMemberResponse toMemberResponse(TeamMember tm) {
        if (tm == null) return null;
        User user = tm.getUser();
        boolean isLeader = tm.getTeam().getLeader().getId().equals(user.getId());
        return TeamMemberResponse.builder()
                .userId(user.getId())
                .name(user.getName())
                .department(user.getDepartment())
                .college(user.getInstitution())
                .role(tm.getRole())
                .avatar(user.getAvatar())
                .verified(user.isVerifiedStudent())
                .isLeader(isLeader)
                .studentId(user.getStudentId())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .build();
    }
}
