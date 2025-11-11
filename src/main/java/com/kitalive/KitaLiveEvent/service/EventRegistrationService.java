package com.kitalive.KitaLiveEvent.service;

import com.kitalive.KitaLiveEvent.dto.EventRegistrationRequest;
import com.kitalive.KitaLiveEvent.dto.EventRegistrationResponse;
import com.kitalive.KitaLiveEvent.model.Event;
import com.kitalive.KitaLiveEvent.model.EventRegistration;
import com.kitalive.KitaLiveEvent.model.User;
import com.kitalive.KitaLiveEvent.repository.EventRegistrationRepository;
import com.kitalive.KitaLiveEvent.repository.EventRepository;
import com.kitalive.KitaLiveEvent.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventRegistrationService {

    private final EventRegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public EventRegistrationResponse register(EventRegistrationRequest request) {
        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (registrationRepository.existsByEventAndEmail(event, request.getEmail())) {
            throw new RuntimeException("This email is already registered for the event");
        }

        User user = null;
        if (request.getUserId() != null) {
            user = userRepository.findById(request.getUserId()).orElse(null);
        }

        EventRegistration registration = EventRegistration.builder()
                .event(event)
                .user(user)
                .name(request.getName())
                .email(request.getEmail())
                .build();

        EventRegistration saved = registrationRepository.save(registration);

        return toResponse(saved);
    }

    public List<EventRegistrationResponse> getRegistrationsForEvent(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        return registrationRepository.findByEvent(event)
                .stream().map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<EventRegistrationResponse> getRegistrationsForUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return registrationRepository.findByUser(user)
                .stream().map(this::toResponse)
                .collect(Collectors.toList());
    }

    public void deleteRegistration(Long id) {
        registrationRepository.deleteById(id);
    }

    private EventRegistrationResponse toResponse(EventRegistration registration) {
        return EventRegistrationResponse.builder()
                .id(registration.getId())
                .eventId(registration.getEvent().getId())
                .userId(registration.getUser() != null ? registration.getUser().getId() : null)
                .name(registration.getName())
                .email(registration.getEmail())
                .eventTitle(registration.getEvent().getTitle())
                .build();
    }
}
