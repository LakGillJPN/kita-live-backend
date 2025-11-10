package com.kitalive.KitaLiveEvent.dto;

import com.kitalive.KitaLiveEvent.model.Role;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Role role = Role.ROLE_USER; // Default to USER role
}
