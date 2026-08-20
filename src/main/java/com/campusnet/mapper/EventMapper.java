package com.campusnet.mapper;

import com.campusnet.dto.event.EventResponse;
import com.campusnet.entity.Event;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {
    public EventResponse toResponse(Event event) {
        if (event == null) return null;
        return EventResponse.builder()
                .id(event.getId())
                .code(event.getCode())
                .title(event.getTitle())
                .organizer(event.getOrganizer())
                .eventType(event.getEventType())
                .maxTeamSize(event.getMaxTeamSize())
                .minTeamSize(event.getMinTeamSize())
                .description(event.getDescription())
                .venue(event.getVenue())
                .state(event.getState())
                .city(event.getCity())
                .mode(event.getMode())
                .status(event.getStatus() != null ? event.getStatus().name().toLowerCase() : null)
                .deadline(event.getDeadline())
                .startDate(event.getStartDate())
                .endDate(event.getEndDate())
                .registrationOpenDate(event.getRegistrationOpenDate())
                .registrationCloseDate(event.getRegistrationCloseDate())
                .build();
    }
}
