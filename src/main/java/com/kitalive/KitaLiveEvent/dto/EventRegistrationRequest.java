package com.kitalive.KitaLiveEvent.dto;

import lombok.Data;

@Data
public class EventRegistrationRequest {
    private Long eventId;
    private Long userId; // optional
    private String name;
    private String email;
}
