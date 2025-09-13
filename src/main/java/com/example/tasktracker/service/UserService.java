package com.example.tasktracker.service;

import com.example.tasktracker.dto.CreateUserDto;
import com.example.tasktracker.dto.UserDto;
import com.example.tasktracker.entity.User;
import com.example.tasktracker.mapper.UserMapper;
import com.example.tasktracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Сервис для работы с пользователями
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Найти всех пользователей
     */
    public Flux<UserDto> findAll() {
        return userRepository.findAll()
                .map(userMapper::toDto);
    }

    /**
     * Найти пользователя по ID
     */
    public Mono<UserDto> findById(String id) {
        return userRepository.findById(id)
                .map(userMapper::toDto);
    }

    /**
     * Создать пользователя
     */
    public Mono<UserDto> create(UserDto userDto) {
        return userRepository.existsByUsername(userDto.getUsername())
                .flatMap(usernameExists -> {
                    if (usernameExists) {
                        return Mono.error(new RuntimeException("Username already exists"));
                    }
                    return userRepository.existsByEmail(userDto.getEmail());
                })
                .flatMap(emailExists -> {
                    if (emailExists) {
                        return Mono.error(new RuntimeException("Email already exists"));
                    }
                    User user = userMapper.toEntityForCreate(userDto);
                    return userRepository.save(user);
                })
                .map(userMapper::toDto);
    }

    /**
     * Создать пользователя с паролем
     */
    public Mono<UserDto> create(CreateUserDto createUserDto) {
        return userRepository.existsByUsername(createUserDto.getUsername())
                .flatMap(usernameExists -> {
                    if (usernameExists) {
                        return Mono.error(new RuntimeException("Username already exists"));
                    }
                    return userRepository.existsByEmail(createUserDto.getEmail());
                })
                .flatMap(emailExists -> {
                    if (emailExists) {
                        return Mono.error(new RuntimeException("Email already exists"));
                    }
                    User user = userMapper.toEntityFromCreateDto(createUserDto);
                    user.setPassword(passwordEncoder.encode(createUserDto.getPassword()));
                    return userRepository.save(user);
                })
                .map(userMapper::toDto);
    }

    /**
     * Обновить пользователя
     */
    public Mono<UserDto> update(String id, UserDto userDto) {
        return userRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("User not found")))
                .flatMap(existingUser -> {
                    // Проверяем, не занят ли новый username другим пользователем
                    if (!existingUser.getUsername().equals(userDto.getUsername())) {
                        return userRepository.existsByUsername(userDto.getUsername())
                                .flatMap(usernameExists -> {
                                    if (usernameExists) {
                                        return Mono.error(new RuntimeException("Username already exists"));
                                    }
                                    return Mono.just(existingUser);
                                });
                    }
                    return Mono.just(existingUser);
                })
                .flatMap(existingUser -> {
                    // Проверяем, не занят ли новый email другим пользователем
                    if (!existingUser.getEmail().equals(userDto.getEmail())) {
                        return userRepository.existsByEmail(userDto.getEmail())
                                .flatMap(emailExists -> {
                                    if (emailExists) {
                                        return Mono.error(new RuntimeException("Email already exists"));
                                    }
                                    return Mono.just(existingUser);
                                });
                    }
                    return Mono.just(existingUser);
                })
                .flatMap(existingUser -> {
                    existingUser.setUsername(userDto.getUsername());
                    existingUser.setEmail(userDto.getEmail());
                    return userRepository.save(existingUser);
                })
                .map(userMapper::toDto);
    }

    /**
     * Удалить пользователя по ID
     */
    public Mono<Void> deleteById(String id) {
        return userRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("User not found")))
                .flatMap(userRepository::delete);
    }

    /**
     * Найти пользователя по ID (для внутреннего использования)
     */
    public Mono<User> findUserById(String id) {
        return userRepository.findById(id);
    }
}
