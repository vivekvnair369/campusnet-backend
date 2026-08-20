package com.campusnet.repository;

import com.campusnet.entity.JoinRequest;
import com.campusnet.enums.JoinRequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JoinRequestRepository extends JpaRepository<JoinRequest, String> {
    List<JoinRequest> findByApplicantId(String applicantId);
    List<JoinRequest> findByTeamId(String teamId);
    List<JoinRequest> findByTeamIdAndStatus(String teamId, JoinRequestStatus status);
    Optional<JoinRequest> findByTeamIdAndApplicantIdAndStatus(String teamId, String applicantId, JoinRequestStatus status);
    boolean existsByTeamIdAndApplicantIdAndStatus(String teamId, String applicantId, JoinRequestStatus status);
}
