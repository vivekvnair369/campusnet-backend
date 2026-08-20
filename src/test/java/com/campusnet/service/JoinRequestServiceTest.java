package com.campusnet.service;

import com.campusnet.dto.joinrequest.CreateJoinRequestRequest;
import com.campusnet.dto.joinrequest.JoinRequestResponse;
import com.campusnet.entity.*;
import com.campusnet.enums.JoinRequestStatus;
import com.campusnet.enums.Role;
import com.campusnet.exception.BadRequestException;
import com.campusnet.exception.DuplicateResourceException;
import com.campusnet.mapper.JoinRequestMapper;
import com.campusnet.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class JoinRequestServiceTest {

    @Mock
    private JoinRequestRepository joinRequestRepository;
    @Mock
    private TeamRepository teamRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private TeamMemberRepository teamMemberRepository;
    @Mock
    private SkillRepository skillRepository;
    @Mock
    private JoinRequestMapper joinRequestMapper;

    @InjectMocks
    private JoinRequestService joinRequestService;

    private User applicant;
    private User leader;
    private Team team;
    private CreateJoinRequestRequest createRequest;

    @BeforeEach
    public void setup() {
        applicant = User.builder()
                .id("usr-std-002")
                .name("Pooja Iyer")
                .email("pooja.iyer@ceg.annauniv.edu")
                .role(Role.STUDENT)
                .build();

        leader = User.builder()
                .id("usr-std-001")
                .name("Aarav Sharma")
                .email("aarav.sharma@nitk.edu.in")
                .role(Role.STUDENT)
                .build();

        team = Team.builder()
                .id("team-001")
                .name("Team AgriVision AI")
                .leader(leader)
                .maxMembers(6)
                .status("forming")
                .members(new ArrayList<>())
                .requiredRoles(new ArrayList<>())
                .build();

        createRequest = CreateJoinRequestRequest.builder()
                .message("I want to join")
                .requestedRole("Hardware Lead")
                .requestedRoleIndex(1)
                .build();
    }

    @Test
    public void testSendJoinRequest_Success() {
        when(userRepository.findByEmail(applicant.getEmail())).thenReturn(Optional.of(applicant));
        when(teamRepository.findById(team.getId())).thenReturn(Optional.of(team));
        when(teamMemberRepository.existsByTeamIdAndUserId(team.getId(), applicant.getId())).thenReturn(false);
        when(joinRequestRepository.existsByTeamIdAndApplicantIdAndStatus(team.getId(), applicant.getId(), JoinRequestStatus.PENDING)).thenReturn(false);
        when(joinRequestRepository.save(any(JoinRequest.class))).thenAnswer(invocation -> invocation.getArgument(0));

        JoinRequestResponse mockResponse = JoinRequestResponse.builder().id("req-123").status("PENDING").build();
        when(joinRequestMapper.toResponse(any(JoinRequest.class))).thenReturn(mockResponse);

        JoinRequestResponse response = joinRequestService.sendJoinRequest(team.getId(), createRequest, applicant.getEmail());

        assertNotNull(response);
        assertEquals("PENDING", response.getStatus());
        verify(joinRequestRepository, times(1)).save(any(JoinRequest.class));
    }

    @Test
    public void testSendJoinRequest_AlreadyMember_ThrowsBadRequest() {
        when(userRepository.findByEmail(applicant.getEmail())).thenReturn(Optional.of(applicant));
        when(teamRepository.findById(team.getId())).thenReturn(Optional.of(team));
        when(teamMemberRepository.existsByTeamIdAndUserId(team.getId(), applicant.getId())).thenReturn(true);

        assertThrows(BadRequestException.class, () -> {
            joinRequestService.sendJoinRequest(team.getId(), createRequest, applicant.getEmail());
        });
    }

    @Test
    public void testSendJoinRequest_DuplicateRequest_ThrowsDuplicateResource() {
        when(userRepository.findByEmail(applicant.getEmail())).thenReturn(Optional.of(applicant));
        when(teamRepository.findById(team.getId())).thenReturn(Optional.of(team));
        when(teamMemberRepository.existsByTeamIdAndUserId(team.getId(), applicant.getId())).thenReturn(false);
        when(joinRequestRepository.existsByTeamIdAndApplicantIdAndStatus(team.getId(), applicant.getId(), JoinRequestStatus.PENDING)).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> {
            joinRequestService.sendJoinRequest(team.getId(), createRequest, applicant.getEmail());
        });
    }

    @Test
    public void testSendJoinRequest_ApplicantIsLeader_ThrowsBadRequest() {
        when(userRepository.findByEmail(leader.getEmail())).thenReturn(Optional.of(leader));
        when(teamRepository.findById(team.getId())).thenReturn(Optional.of(team));

        assertThrows(BadRequestException.class, () -> {
            joinRequestService.sendJoinRequest(team.getId(), createRequest, leader.getEmail());
        });
    }

    @Test
    public void testAcceptJoinRequest_NotLeader_ThrowsBadRequest() {
        JoinRequest joinRequest = JoinRequest.builder()
                .id("req-123")
                .team(team)
                .applicant(applicant)
                .status(JoinRequestStatus.PENDING)
                .build();

        when(joinRequestRepository.findById("req-123")).thenReturn(Optional.of(joinRequest));

        assertThrows(BadRequestException.class, () -> {
            joinRequestService.acceptJoinRequest("req-123", "someotheruser@test.com");
        });
    }
}
