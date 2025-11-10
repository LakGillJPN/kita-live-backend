package com.kitalive.KitaLiveEvent.security;

import com.kitalive.KitaLiveEvent.model.User;
import com.kitalive.KitaLiveEvent.model.Admin;
import com.kitalive.KitaLiveEvent.repository.UserRepository;
import com.kitalive.KitaLiveEvent.repository.AdminRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    private final AdminRepository adminRepository;

    public CustomUserDetailsService(UserRepository userRepository, AdminRepository adminRepository) {
        this.userRepository = userRepository;
        this.adminRepository = adminRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Prefer admins first to avoid querying users for admin logins
        Admin admin = adminRepository.findByEmail(email).orElse(null);
        if (admin != null) {
            return new AdminUserDetails(admin);
        }
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Account not found with email: " + email));
        return new CustomUserDetails(user);
    }
}
