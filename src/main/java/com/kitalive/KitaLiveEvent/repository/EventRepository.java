package com.kitalive.KitaLiveEvent.repository;

import com.kitalive.KitaLiveEvent.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> { }