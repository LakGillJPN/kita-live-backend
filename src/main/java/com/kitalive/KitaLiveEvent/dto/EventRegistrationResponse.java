package com.kitalive.KitaLiveEvent.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EventRegistrationResponse {
    private Long id;
    private Long eventId;
    private Long userId;
    private String name;
    private String email;
    private String eventTitle;
}
