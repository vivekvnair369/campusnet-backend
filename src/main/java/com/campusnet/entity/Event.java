package com.campusnet.entity;

import com.campusnet.enums.EventStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {
    @Id
    private String id;

    private String code;

    @Column(nullable = false)
    private String title;

    private String organizer;
    private String eventType;
    private Integer maxTeamSize;
    private Integer minTeamSize;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String venue;
    private String state;
    private String city;
    private String mode;

    @Enumerated(EnumType.STRING)
    private EventStatus status;

    private String deadline;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime registrationOpenDate;
    private LocalDateTime registrationCloseDate;
}
