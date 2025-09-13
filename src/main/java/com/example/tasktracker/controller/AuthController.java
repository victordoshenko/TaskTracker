package com.example.tasktracker.controller;

import com.example.tasktracker.dto.CreateUserDto;
import com.example.tasktracker.dto.UserDto;
import com.example.tasktracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;

/**
 * Контроллер для аутентификации и регистрации
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;

    @Autowired
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Регистрация нового пользователя
     */
    @PostMapping("/register")
    public Mono<ResponseEntity<UserDto>> register(@Valid @RequestBody CreateUserDto createUserDto) {
        return userService.create(createUserDto)
                .map(createdUser -> ResponseEntity.status(HttpStatus.CREATED).body(createdUser))
                .onErrorReturn(ResponseEntity.badRequest().build());
    }
}
