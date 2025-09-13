package com.example.tasktracker.config;

import com.example.tasktracker.entity.User;
import com.example.tasktracker.enums.RoleType;
import com.example.tasktracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.HashSet;
import java.util.Set;

/**
 * Инициализатор данных для создания пользователей по умолчанию
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Создаем пользователя с ролью USER
        userRepository.findByUsername("user")
                .switchIfEmpty(createUser("user", "user@example.com", "password", RoleType.ROLE_USER))
                .doOnNext(user -> System.out.println("User found/created: " + user.getUsername() + " with roles: " + user.getRoles()))
                .doOnError(error -> System.err.println("Error creating user: " + error.getMessage()))
                .subscribe();

        // Создаем пользователя с ролью MANAGER
        userRepository.findByUsername("manager")
                .switchIfEmpty(createUser("manager", "manager@example.com", "password", RoleType.ROLE_MANAGER))
                .doOnNext(user -> System.out.println("Manager found/created: " + user.getUsername() + " with roles: " + user.getRoles()))
                .doOnError(error -> System.err.println("Error creating manager: " + error.getMessage()))
                .subscribe();
    }

    private Mono<User> createUser(String username, String email, String password, RoleType role) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        
        Set<RoleType> roles = new HashSet<>();
        roles.add(role);
        user.setRoles(roles);
        
        return userRepository.save(user);
    }
}
