package com.example.tasktracker.controller;

import com.example.tasktracker.dto.UserDto;
import com.example.tasktracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;

/**
 * Контроллер для работы с пользователями
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Найти всех пользователей
     */
    @GetMapping
    public Flux<UserDto> findAll() {
        return userService.findAll();
    }

    /**
     * Найти пользователя по ID
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<UserDto>> findById(@PathVariable String id) {
        return userService.findById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /**
     * Создать пользователя
     */
    @PostMapping
    public Mono<ResponseEntity<UserDto>> create(@Valid @RequestBody UserDto userDto) {
        return userService.create(userDto)
                .map(createdUser -> ResponseEntity.status(HttpStatus.CREATED).body(createdUser))
                .onErrorReturn(ResponseEntity.badRequest().build());
    }

    /**
     * Обновить пользователя
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<UserDto>> update(@PathVariable String id, @Valid @RequestBody UserDto userDto) {
        return userService.update(id, userDto)
                .map(ResponseEntity::ok)
                .onErrorReturn(ResponseEntity.badRequest().build());
    }

    /**
     * Удалить пользователя по ID
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteById(@PathVariable String id) {
        return userService.deleteById(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()))
                .onErrorReturn(ResponseEntity.notFound().build());
    }
}
