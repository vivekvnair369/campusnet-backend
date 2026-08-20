package com.campusnet.service;

import com.campusnet.dto.joinrequest.CreateJoinRequestRequest;
import com.campusnet.dto.joinrequest.JoinRequestResponse;
import com.campusnet.entity.*;
import com.campusnet.enums.JoinRequestStatus;
import com.campusnet.exception.BadRequestException;
import com.campusnet.exception.DuplicateResourceException;
import com.campusnet.exception.ResourceNotFoundException;
import com.campusnet.mapper.JoinRequestMapper;
import com.campusnet.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class JoinRequestService {

    private final JoinRequestRepository joinRequestRepository;
    private final TeamRepository teamRepository;
    private final UserRepository userRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final SkillRepository skillRepository;
    private final JoinRequestMapper joinRequestMapper;

    public JoinRequestService(JoinRequestRepository joinRequestRepository, TeamRepository teamRepository,
                              UserRepository userRepository, TeamMemberRepository teamMemberRepository,
                              SkillRepository skillRepository, JoinRequestMapper joinRequestMapper) {
        this.joinRequestRepository = joinRequestRepository;
        this.teamRepository = teamRepository;
        this.userRepository = userRepository;
        this.teamMemberRepository = teamMemberRepository;
        this.skillRepository = skillRepository;
        this.joinRequestMapper = joinRequestMapper;
    }

    public List<JoinRequestResponse> getMyJoinRequests(String applicantEmail) {
        User applicant = userRepository.findByEmail(applicantEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + applicantEmail));

        return joinRequestRepository.findByApplicantId(applicant.getId()).stream()
                .map(joinRequestMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<JoinRequestResponse> getTeamJoinRequests(String teamId, String leaderEmail) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with id: " + teamId));

        if (!team.getLeader().getEmail().equals(leaderEmail)) {
            throw new BadRequestException("Only the Team Leader can view team join requests.");
        }

        return joinRequestRepository.findByTeamId(teamId).stream()
                .map(joinRequestMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public JoinRequestResponse sendJoinRequest(String teamId, CreateJoinRequestRequest request, String applicantEmail) {
        User applicant = userRepository.findByEmail(applicantEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + applicantEmail));

        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found: " + teamId));

        if (team.getLeader().getId().equals(applicant.getId())) {
            throw new BadRequestException("You are the leader of this team and cannot send a join request.");
        }

        if (teamMemberRepository.existsByTeamIdAndUserId(teamId, applicant.getId())) {
            throw new BadRequestException("You are already a member of this team.");
        }

        if (joinRequestRepository.existsByTeamIdAndApplicantIdAndStatus(teamId, applicant.getId(), JoinRequestStatus.PENDING)) {
            throw new DuplicateResourceException("You already have a pending join request for this team.");
        }

        if (team.getMembers().size() >= team.getMaxMembers()) {
            throw new BadRequestException("Team is already full.");
        }

        List<Skill> skillList = new ArrayList<>();
        if (request.getRequestedSkills() != null) {
            for (String skillName : request.getRequestedSkills()) {
                Skill skill = skillRepository.findByName(skillName)
                        .orElseGet(() -> skillRepository.save(Skill.builder().name(skillName).build()));
                skillList.add(skill);
            }
        }

        String requestId = "req-" + UUID.randomUUID().toString().substring(0, 8);

        JoinRequest joinRequest = JoinRequest.builder()
                .id(requestId)
                .team(team)
                .applicant(applicant)
                .message(request.getMessage())
                .status(JoinRequestStatus.PENDING)
                .requestedRole(request.getRequestedRole())
                .requestedRoleIndex(request.getRequestedRoleIndex())
                .requestedSkills(skillList)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        JoinRequest savedRequest = joinRequestRepository.save(joinRequest);
        return joinRequestMapper.toResponse(savedRequest);
    }

    @Transactional
    public void acceptJoinRequest(String requestId, String leaderEmail) {
        JoinRequest request = joinRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Join request not found: " + requestId));

        if (!request.getStatus().equals(JoinRequestStatus.PENDING)) {
            throw new BadRequestException("Join request is not in PENDING status.");
        }

        Team team = request.getTeam();
        if (!team.getLeader().getEmail().equals(leaderEmail)) {
            throw new BadRequestException("Only the Team Leader can accept join requests.");
        }

        if (team.getMembers().size() >= team.getMaxMembers()) {
            throw new BadRequestException("Team capacity exceeded. Cannot accept new members.");
        }

        User applicant = request.getApplicant();
        if (teamMemberRepository.existsByTeamIdAndUserId(team.getId(), applicant.getId())) {
            request.setStatus(JoinRequestStatus.ACCEPTED);
            joinRequestRepository.save(request);
            throw new BadRequestException("Applicant is already a member of this team.");
        }

        String memberRole = request.getRequestedRole() != null ? request.getRequestedRole() : "Member";

        if (request.getRequestedRoleIndex() != null && request.getRequestedRoleIndex() < team.getRequiredRoles().size()) {
            Team.RequiredRole reqRole = team.getRequiredRoles().get(request.getRequestedRoleIndex());
            reqRole.setFilled(true);
            reqRole.setFilledBy(applicant.getName());
            memberRole = reqRole.getRole();
        } else {
            for (Team.RequiredRole reqRole : team.getRequiredRoles()) {
                if (!reqRole.isFilled()) {
                    reqRole.setFilled(true);
                    reqRole.setFilledBy(applicant.getName());
                    memberRole = reqRole.getRole();
                    break;
                }
            }
        }

        TeamMember teamMember = TeamMember.builder()
                .team(team)
                .user(applicant)
                .role(memberRole)
                .joinedAt(LocalDateTime.now())
                .build();

        teamMemberRepository.save(teamMember);

        request.setStatus(JoinRequestStatus.ACCEPTED);
        request.setUpdatedAt(LocalDateTime.now());
        joinRequestRepository.save(request);

        if (team.getMembers().size() + 1 >= team.getMaxMembers()) {
            team.setStatus("active");
            teamRepository.save(team);
        }
    }

    @Transactional
    public void rejectJoinRequest(String requestId, String leaderEmail) {
        JoinRequest request = joinRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Join request not found: " + requestId));

        if (!request.getStatus().equals(JoinRequestStatus.PENDING)) {
            throw new BadRequestException("Join request is not in PENDING status.");
        }

        Team team = request.getTeam();
        if (!team.getLeader().getEmail().equals(leaderEmail)) {
            throw new BadRequestException("Only the Team Leader can reject join requests.");
        }

        request.setStatus(JoinRequestStatus.REJECTED);
        request.setUpdatedAt(LocalDateTime.now());
        joinRequestRepository.save(request);
    }

    @Transactional
    public void cancelJoinRequest(String requestId, String applicantEmail) {
        JoinRequest request = joinRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Join request not found: " + requestId));

        if (!request.getApplicant().getEmail().equals(applicantEmail)) {
            throw new BadRequestException("Only the applicant who submitted the request can cancel it.");
        }

        if (!request.getStatus().equals(JoinRequestStatus.PENDING)) {
            throw new BadRequestException("Only PENDING requests can be cancelled/withdrawn.");
        }

        joinRequestRepository.delete(request);
    }
}
