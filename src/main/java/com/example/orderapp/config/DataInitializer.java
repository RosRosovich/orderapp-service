package com.example.orderapp.config;

import com.example.orderapp.entity.Role;
import com.example.orderapp.entity.User;
import com.example.orderapp.repository.RoleRepository;
import com.example.orderapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Создаём роли, если их нет
        Role userRole = roleRepository.findByName("USER")
                .orElseGet(() -> roleRepository.save(Role.builder().name("USER").build()));
        Role adminRole = roleRepository.findByName("ADMIN")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ADMIN").build()));

        // Создаём обычного пользователя
        if (userRepository.findByEmail("user@example.com").isEmpty()) {
            Set<Role> userRoles = new HashSet<>();
            userRoles.add(userRole);

            User user = User.builder()
                    .firstName("Обычный")
                    .lastName("Пользователь")
                    .email("user@example.com")
                    .password(passwordEncoder.encode("user123"))
                    .phone("375291234567")
                    .enabled(true)
                    .roles(userRoles)
                    .build();
            userRepository.save(user);
        }

        // Создаём администратора
        if (userRepository.findByEmail("admin@example.com").isEmpty()) {
            Set<Role> adminRoles = new HashSet<>();
            adminRoles.add(adminRole);
            adminRoles.add(userRole);

            User admin = User.builder()
                    .firstName("Администратор")
                    .lastName("Системы")
                    .email("admin@example.com")
                    .password(passwordEncoder.encode("admin123"))
                    .phone("375331234567")
                    .enabled(true)
                    .roles(adminRoles)
                    .build();
            userRepository.save(admin);
        }

        System.out.println("Данные загружены: user@example.com / user123, admin@example.com / admin123");
    }
}