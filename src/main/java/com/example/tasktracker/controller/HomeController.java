package com.example.tasktracker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

/**
 * Контроллер для корневого пути
 */
@RestController
public class HomeController {

    @GetMapping("/")
    public Mono<Map<String, String>> home() {
        return Mono.just(Map.of(
            "message", "Task Tracker API",
            "version", "1.0.0",
            "status", "running"
        ));
    }
}
