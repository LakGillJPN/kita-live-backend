package com.kitalive.KitaLiveEvent.controller;

import com.kitalive.KitaLiveEvent.dto.EventRegistrationRequest;
import com.kitalive.KitaLiveEvent.dto.EventRegistrationResponse;
import com.kitalive.KitaLiveEvent.service.EventRegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/event-registrations")
@RequiredArgsConstructor
public class EventRegistrationController {

    private final EventRegistrationService registrationService;

    // ✅ Register for an event (JSON body)
    @PostMapping("/register")
    public ResponseEntity<EventRegistrationResponse> register(
            @RequestBody EventRegistrationRequest request
    ) {
        EventRegistrationResponse response = registrationService.register(request);
        return ResponseEntity.ok(response);
    }

    // ✅ Get all registrations for an event
    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<EventRegistrationResponse>> getByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(registrationService.getRegistrationsForEvent(eventId));
    }

    // ✅ Get all registrations by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<EventRegistrationResponse>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(registrationService.getRegistrationsForUser(userId));
    }

    // ✅ Delete a registration
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        registrationService.deleteRegistration(id);
        return ResponseEntity.noContent().build();
    }
}
