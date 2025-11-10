package com.kitalive.KitaLiveEvent.config;

import com.kitalive.KitaLiveEvent.model.Event;
import com.kitalive.KitaLiveEvent.repository.EventRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.InputStream;
import java.util.List;

@Configuration
public class EventSeeder {

    @Bean
    CommandLineRunner loadEventData(EventRepository eventRepository) {
        return args -> {
            if (eventRepository.count() == 0) {
                ObjectMapper mapper = new ObjectMapper();
                mapper.findAndRegisterModules(); // supports LocalDateTime

                try (InputStream inputStream = getClass()
                        .getResourceAsStream("/seed/events.json")) {

                    List<Event> events = mapper.readValue(inputStream, new TypeReference<>() {});
                    eventRepository.saveAll(events);

                    System.out.println("✅ Seeded " + events.size() + " events from JSON file.");
                } catch (Exception e) {
                    System.err.println("❌ Failed to seed event data: " + e.getMessage());
                }
            } else {
                System.out.println("⚠️ Event table already contains data. Skipping seed.");
            }
        };
    }
}
