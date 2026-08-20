package com.campusnet.mapper;

import com.campusnet.dto.joinrequest.JoinRequestResponse;
import com.campusnet.entity.JoinRequest;
import com.campusnet.entity.Skill;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

@Component
public class JoinRequestMapper {
    public JoinRequestResponse toResponse(JoinRequest request) {
        if (request == null) return null;
        return JoinRequestResponse.builder()
                .id(request.getId())
                .teamId(request.getTeam().getId())
                .teamName(request.getTeam().getName())
                .applicantId(request.getApplicant().getId())
                .applicantName(request.getApplicant().getName())
                .message(request.getMessage())
                .requestedRole(request.getRequestedRole())
                .requestedRoleIndex(request.getRequestedRoleIndex())
                .status(request.getStatus().name())
                .requestedSkills(request.getRequestedSkills().stream().map(Skill::getName).collect(Collectors.toList()))
                .createdAt(request.getCreatedAt() != null ? request.getCreatedAt().format(DateTimeFormatter.ISO_DATE_TIME) : null)
                .updatedAt(request.getUpdatedAt() != null ? request.getUpdatedAt().format(DateTimeFormatter.ISO_DATE_TIME) : null)
                .build();
    }
}
