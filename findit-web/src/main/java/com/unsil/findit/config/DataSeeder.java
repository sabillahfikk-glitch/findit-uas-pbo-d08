package com.unsil.findit.config;

import com.unsil.findit.model.entity.Admin;
import com.unsil.findit.model.entity.Member;
import com.unsil.findit.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByEmail("admin@findit.local")) {
                userRepository.save(new Admin("Admin FindIt", "admin@findit.local",
                        passwordEncoder.encode("admin123"), "ADM-001"));
            }
            if (!userRepository.existsByEmail("member@findit.local")) {
                userRepository.save(new Member("Member Demo", "member@findit.local",
                        passwordEncoder.encode("member123"), "08123456789"));
            }
        };
    }
}
