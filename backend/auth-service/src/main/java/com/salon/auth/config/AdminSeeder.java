package com.salon.auth.config;

import com.salon.auth.model.Role;
import com.salon.auth.model.User;
import com.salon.auth.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminSeeder {
    @Bean
    CommandLineRunner seedAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            String email = "admin@salon.com";
            if (!userRepository.existsByEmail(email)) {
                User admin = new User();
                admin.setName("Administrador");
                admin.setEmail(email);
                admin.setPassword(passwordEncoder.encode("Admin12345"));
                admin.setRole(Role.ADMIN);
                userRepository.save(admin);
            }
        };
    }
}
