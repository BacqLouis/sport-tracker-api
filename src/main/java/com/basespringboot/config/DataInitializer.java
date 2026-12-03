package com.basespringboot.config;

import com.basespringboot.entity.User;
import com.basespringboot.entity.Workout;
import com.basespringboot.repository.UserRepository;
import com.basespringboot.repository.WorkoutRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository userRepository,
                               WorkoutRepository workoutRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() > 0) {
                return;
            }

            String password = passwordEncoder.encode("password123");

            User louis = userRepository.save(new User(null, "Louis", "Bacler", "louis@test.fr", "louis", password));
            User kilian = userRepository.save(new User(null, "Kilian", "Thomas", "kilian@test.fr", "kilian", password));
            User isaac = userRepository.save(new User(null, "Isaac", "Pille-Yard", "isaac@test.fr", "isaac", password));

            workoutRepository.save(new Workout(null, "Course", LocalDate.of(2026, 12, 1), 45, louis));
            workoutRepository.save(new Workout(null, "Musculation", LocalDate.of(2026, 12, 2), 60, kilian));
            workoutRepository.save(new Workout(null, "Natation", LocalDate.of(2026, 12, 3), 30, isaac));
        };
    }
}