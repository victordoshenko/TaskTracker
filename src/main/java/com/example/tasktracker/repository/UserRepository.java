package com.example.tasktracker.repository;

import com.example.tasktracker.entity.User;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

/**
 * Репозиторий для работы с пользователями
 */
@Repository
public interface UserRepository extends ReactiveMongoRepository<User, String> {

    /**
     * Найти пользователя по username
     */
    Mono<User> findByUsername(String username);

    /**
     * Найти пользователя по email
     */
    Mono<User> findByEmail(String email);

    /**
     * Проверить существование пользователя по username
     */
    Mono<Boolean> existsByUsername(String username);

    /**
     * Проверить существование пользователя по email
     */
    Mono<Boolean> existsByEmail(String email);
}
