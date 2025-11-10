package com.kitalive.KitaLiveEvent.service;

import com.kitalive.KitaLiveEvent.model.Event;
import com.kitalive.KitaLiveEvent.repository.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Event not found: " + id));
    }

    public Event updateEvent(Long id, Event updated) {
        Event existing = getEventById(id);
        // Update mutable fields
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setVenue(updated.getVenue());
        existing.setStartTime(updated.getStartTime());
        existing.setEndTime(updated.getEndTime());
        existing.setCapacity(updated.getCapacity());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setImageUrl(updated.getImageUrl());
        return eventRepository.save(existing);
    }

    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new NoSuchElementException("Event not found: " + id);
        }
        eventRepository.deleteById(id);
    }
}