package com.company.backend.config;

import com.company.backend.entity.Role;
import com.company.backend.entity.User;
import com.company.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * DataInitializer - Initializes default data on application startup
 * Creates default admin user and sample users for testing
 *
 * CURRENT ROLES:
 * - Creates one ADMIN user for system administration
 * - Creates one USER for testing standard functionality
 *
 * REUSABILITY:
 * This class is reusable across different projects
 * Modify default users and roles as needed
 * Comment out or disable in production after initial setup
 *
 * @author Senior Java Developer
 * @version 2.0
 */
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create default admin user if not exists
        createDefaultAdminUser();

        // Create sample users for testing (development only)
        createSampleUsers();
    }

    /**
     * Create default admin user
     */
    private void createDefaultAdminUser() {
        String adminUsername = "admin";

        if (!userRepository.existsByUsername(adminUsername)) {
            User admin = User.builder()
                    .username(adminUsername)
                    .email("admin@laitusneo.com")
                    .password(passwordEncoder.encode("admin@123"))
                    .fullName("System Administrator")
                    .phoneNumber("+1234567890")
                    .roles(Role.ROLE_ADMIN.getRoleName())
                    .status("ACTIVE")
                    .passwordChangeRequired(false)
                    .passwordExpiresAt(LocalDateTime.now().plusYears(1))
                    .failedLoginAttempts(0)
                    .deleted(false)
                    .build();

            userRepository.save(admin);
            System.out.println("✅ Default admin user created: admin / admin@123");
        }
    }

    /**
     * Create sample users for testing (development only)
     * Remove or comment out in production
     */
    private void createSampleUsers() {
        // Sample Regular User for testing
        createUserIfNotExists(
                "testuser",
                "user@laitusneo.com",
                "user@123",
                "Test User",
                Set.of(Role.ROLE_USER.getRoleName())
        );

        // Sample Admin User (additional admin for testing)
        createUserIfNotExists(
                "testadmin",
                "testadmin@laitusneo.com",
                "admin@123",
                "Test Administrator",
                Set.of(Role.ROLE_ADMIN.getRoleName())
        );
    }

    /**
     * Create user if not exists
     */
    private void createUserIfNotExists(
            String username,
            String email,
            String password,
            String fullName,
            Set<String> roles) {

        if (!userRepository.existsByUsername(username)) {
            User user = User.builder()
                    .username(username)
                    .email(email)
                    .password(passwordEncoder.encode(password))
                    .fullName(fullName)
                    .phoneNumber("+1234567890")
                    .roles(String.join(",", roles))
                    .status("ACTIVE")
                    .passwordChangeRequired(false)
                    .passwordExpiresAt(LocalDateTime.now().plusMonths(6))
                    .failedLoginAttempts(0)
                    .deleted(false)
                    .build();

            userRepository.save(user);
        }
    }
}
