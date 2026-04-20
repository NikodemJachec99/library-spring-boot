package edu.bi.springdemo.security;

import edu.bi.springdemo.entity.User;
import edu.bi.springdemo.entity.UserRole;
import edu.bi.springdemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String bootstrapUsername;
    private final String bootstrapPassword;
    private final UserRole bootstrapRole;

    public DataInitializer(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.bootstrap.staff.username:admin}") String bootstrapUsername,
            @Value("${app.bootstrap.staff.password:admin123}") String bootstrapPassword,
            @Value("${app.bootstrap.staff.role:STAFF}") UserRole bootstrapRole) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.bootstrapUsername = bootstrapUsername;
        this.bootstrapPassword = bootstrapPassword;
        this.bootstrapRole = bootstrapRole;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }

        User bootstrapUser = new User();
        bootstrapUser.setUsername(bootstrapUsername);
        bootstrapUser.setPasswordHash(passwordEncoder.encode(bootstrapPassword));
        bootstrapUser.setRole(bootstrapRole);
        userRepository.save(bootstrapUser);
    }
}
