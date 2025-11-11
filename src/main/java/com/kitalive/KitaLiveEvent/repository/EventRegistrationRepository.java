package com.kitalive.KitaLiveEvent.repository;

import com.kitalive.KitaLiveEvent.model.EventRegistration;
import com.kitalive.KitaLiveEvent.model.Event;
import com.kitalive.KitaLiveEvent.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRegistrationRepository extends JpaRepository<EventRegistration, Long> {

    List<EventRegistration> findByEvent(Event event);

    List<EventRegistration> findByUser(User user);

    boolean existsByEventAndEmail(Event event, String email);
}
