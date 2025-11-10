package com.kitalive.KitaLiveEvent.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String name;

    @Column(nullable = false)
    private String password; // stored encoded

    @Enumerated(EnumType.STRING)
    private Role role = Role.ROLE_USER;

    private Instant createdAt = Instant.now();
}
