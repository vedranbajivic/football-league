package com.fleague.security.config;

import com.fleague.security.model.User;
import com.fleague.security.model.enums.Role;
import com.fleague.security.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            if (userRepository.findByUsername("admin") == null) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setFirstName("Admin");
                admin.setLastName("Admin");
                admin.setEmail("admin@example.com");
                admin.setPassword(new BCryptPasswordEncoder(12).encode("admin123"));
                admin.setRole(Role.ADMIN);
                userRepository.save(admin);
                System.out.println("Admin korisnik kreiran.");
            }

            if (userRepository.findByUsername("user") == null) {
                User user = new User();
                user.setUsername("user");
                user.setFirstName("User");
                user.setLastName("User");
                user.setEmail("user@example.com");
                user.setPassword(new BCryptPasswordEncoder(12).encode("user123"));
                user.setRole(Role.USER);
                userRepository.save(user);
                System.out.println("User korisnik kreiran.");
            }
        };
    }
}
