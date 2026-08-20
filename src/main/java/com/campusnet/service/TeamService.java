package com.campusnet.service;

import com.campusnet.dto.team.CreateTeamRequest;
import com.campusnet.dto.team.TeamResponse;
import com.campusnet.dto.team.UpdateTeamRequest;
import com.campusnet.entity.*;
import com.campusnet.exception.BadRequestException;
import com.campusnet.exception.ResourceNotFoundException;
import com.campusnet.mapper.TeamMapper;
import com.campusnet.repository.EventRepository;
import com.campusnet.repository.TeamMemberRepository;
import com.campusnet.repository.TeamRepository;
import com.campusnet.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TeamService {

    private final TeamRepository teamRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final TeamMapper teamMapper;

    public TeamService(TeamRepository teamRepository, UserRepository userRepository,
            EventRepository eventRepository, TeamMemberRepository teamMemberRepository,
            TeamMapper teamMapper) {
        this.teamRepository = teamRepository;
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
        this.teamMemberRepository = teamMemberRepository;
        this.teamMapper = teamMapper;
    }

    public List<TeamResponse> getAllTeams(String eventId) {
        List<Team> teams;
        if (eventId != null && !eventId.isBlank()) {
            teams = teamRepository.findByEventId(eventId);
        } else {
            teams = teamRepository.findAll();
        }
        return teams.stream()
                .map(teamMapper::toResponse)
                .collect(Collectors.toList());
    }

    public TeamResponse getTeamById(String id) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with id: " + id));
        return teamMapper.toResponse(team);
    }

    @Transactional
    public TeamResponse createTeam(CreateTeamRequest request, String leaderEmail) {
        User leader = userRepository.findByEmail(leaderEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + leaderEmail));

        String eventId = request.getEventId();
        if (eventId == null || eventId.isBlank()) {
            List<Event> events = eventRepository.findAll();
            if (!events.isEmpty()) {
                eventId = events.get(0).getId();
            } else {
                throw new BadRequestException("No events exist in database to create a team for.");
            }
        }
        final String finalEventId = eventId;

        Event event = eventRepository.findById(finalEventId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Event not found with id: " + finalEventId));

        int maxMembers = request.getMaxMembers() != null ? request.getMaxMembers() : 6;

        String teamId = "team-" + UUID.randomUUID().toString().substring(0, 8);

        Team team = Team.builder()
                .id(teamId)
                .name(request.getName())
                .projectName(
                        request.getProjectName() != null ? request.getProjectName() : request.getName() + " Initiative")
                .projectId("proj-" + UUID.randomUUID().toString().substring(0, 8))
                .domain(request.getDomain() != null ? request.getDomain() : "General Innovation")
                .leader(leader)
                .maxMembers(maxMembers)
                .status("forming")
                .createdAt(LocalDateTime.now())
                .event(event)
                .build();

        List<Team.RequiredRole> requiredRoles = new ArrayList<>();
        if (request.getRequiredRoles() != null && !request.getRequiredRoles().isEmpty()) {
            for (int i = 0; i < request.getRequiredRoles().size(); i++) {
                CreateTeamRequest.RequiredRoleDto dto = request.getRequiredRoles().get(i);
                boolean isFirst = (i == 0);
                requiredRoles.add(Team.RequiredRole.builder()
                        .role(dto.getRole())
                        .departmentHint(dto.getDepartmentHint())
                        .filled(isFirst)
                        .filledBy(isFirst ? leader.getName() : null)
                        .build());
            }
        } else {
            String primaryRole = "Team Leader";
            requiredRoles.add(new Team.RequiredRole(primaryRole, leader.getDepartment(), true, leader.getName()));
            requiredRoles.add(new Team.RequiredRole("Technical Lead", "CSE / IT", false, null));
            requiredRoles.add(new Team.RequiredRole("Hardware Engineer", "ECE / EEE", false, null));
            requiredRoles.add(new Team.RequiredRole("Design Lead", "UX / Design", false, null));
            requiredRoles.add(new Team.RequiredRole("Domain Expert", "Department Specific", false, null));
            requiredRoles.add(new Team.RequiredRole("Compliance Lead", "Management / Safety", false, null));
        }

        team.setRequiredRoles(requiredRoles);

        String leaderRole = requiredRoles.get(0).getRole();
        TeamMember leaderMember = TeamMember.builder()
                .team(team)
                .user(leader)
                .role(leaderRole)
                .joinedAt(LocalDateTime.now())
                .build();

        team.getMembers().add(leaderMember);

        Team savedTeam = teamRepository.save(team);
        return teamMapper.toResponse(savedTeam);
    }

    @Transactional
    public TeamResponse updateTeam(String teamId, UpdateTeamRequest request, String leaderEmail) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with id: " + teamId));

        if (!team.getLeader().getEmail().equals(leaderEmail)) {
            throw new BadRequestException("Only the Team Leader can update team details.");
        }

        if (request.getName() != null)
            team.setName(request.getName());
        if (request.getProjectName() != null)
            team.setProjectName(request.getProjectName());
        if (request.getDomain() != null)
            team.setDomain(request.getDomain());
        if (request.getStatus() != null)
            team.setStatus(request.getStatus());

        Team savedTeam = teamRepository.save(team);
        return teamMapper.toResponse(savedTeam);
    }
}
