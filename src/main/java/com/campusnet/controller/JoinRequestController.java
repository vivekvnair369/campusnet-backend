package com.campusnet.controller;

import com.campusnet.dto.joinrequest.CreateJoinRequestRequest;
import com.campusnet.dto.joinrequest.JoinRequestResponse;
import com.campusnet.service.JoinRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class JoinRequestController {

    private final JoinRequestService joinRequestService;

    public JoinRequestController(JoinRequestService joinRequestService) {
        this.joinRequestService = joinRequestService;
    }

    @GetMapping("/join-requests/my")
    public ResponseEntity<List<JoinRequestResponse>> getMyJoinRequests(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(joinRequestService.getMyJoinRequests(userDetails.getUsername()));
    }

    @GetMapping("/teams/{teamId}/join-requests")
    public ResponseEntity<List<JoinRequestResponse>> getTeamJoinRequests(
            @PathVariable String teamId,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(joinRequestService.getTeamJoinRequests(teamId, userDetails.getUsername()));
    }

    @PostMapping("/teams/{teamId}/join-requests")
    public ResponseEntity<JoinRequestResponse> sendJoinRequest(
            @PathVariable String teamId,
            @Valid @RequestBody CreateJoinRequestRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return new ResponseEntity<>(joinRequestService.sendJoinRequest(teamId, request, userDetails.getUsername()), HttpStatus.CREATED);
    }

    @PostMapping("/join-requests/{requestId}/accept")
    public ResponseEntity<Void> acceptJoinRequest(
            @PathVariable String requestId,
            @AuthenticationPrincipal UserDetails userDetails) {
        joinRequestService.acceptJoinRequest(requestId, userDetails.getUsername());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/join-requests/{requestId}/reject")
    public ResponseEntity<Void> rejectJoinRequest(
            @PathVariable String requestId,
            @AuthenticationPrincipal UserDetails userDetails) {
        joinRequestService.rejectJoinRequest(requestId, userDetails.getUsername());
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/join-requests/{requestId}")
    public ResponseEntity<Void> cancelJoinRequest(
            @PathVariable String requestId,
            @AuthenticationPrincipal UserDetails userDetails) {
        joinRequestService.cancelJoinRequest(requestId, userDetails.getUsername());
        return ResponseEntity.noContent().build();
    }
}
