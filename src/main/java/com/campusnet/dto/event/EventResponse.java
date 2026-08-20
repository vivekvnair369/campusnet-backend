package com.campusnet.dto.event;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventResponse {
    private String id;
    private String code;
    private String title;
    private String organizer;
    private String eventType;
    private Integer maxTeamSize;
    private Integer minTeamSize;
    private String description;
    private String venue;
    private String state;
    private String city;
    private String mode;
    private String status;
    private String deadline;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime registrationOpenDate;
    private LocalDateTime registrationCloseDate;
}
