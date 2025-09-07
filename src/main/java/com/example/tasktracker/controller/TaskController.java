package com.example.tasktracker.controller;

import com.example.tasktracker.dto.CreateTaskDto;
import com.example.tasktracker.dto.TaskDto;
import com.example.tasktracker.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;

/**
 * Контроллер для работы с задачами
 */
@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * Найти все задачи
     */
    @GetMapping
    public Flux<TaskDto> findAll() {
        return taskService.findAll();
    }

    /**
     * Найти задачу по ID
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<TaskDto>> findById(@PathVariable String id) {
        return taskService.findById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /**
     * Создать задачу
     */
    @PostMapping
    public Mono<ResponseEntity<TaskDto>> create(@Valid @RequestBody CreateTaskDto createTaskDto) {
        return taskService.create(createTaskDto)
                .map(createdTask -> ResponseEntity.status(HttpStatus.CREATED).body(createdTask))
                .onErrorReturn(ResponseEntity.badRequest().build());
    }

    /**
     * Обновить задачу
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<TaskDto>> update(@PathVariable String id, @Valid @RequestBody TaskDto taskDto) {
        return taskService.update(id, taskDto)
                .map(ResponseEntity::ok)
                .onErrorReturn(ResponseEntity.badRequest().build());
    }

    /**
     * Добавить наблюдателя в задачу
     */
    @PostMapping("/{id}/observers/{observerId}")
    public Mono<ResponseEntity<TaskDto>> addObserver(@PathVariable String id, @PathVariable String observerId) {
        return taskService.addObserver(id, observerId)
                .map(ResponseEntity::ok)
                .onErrorReturn(ResponseEntity.badRequest().build());
    }

    /**
     * Удалить задачу по ID
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteById(@PathVariable String id) {
        return taskService.deleteById(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()))
                .onErrorReturn(ResponseEntity.notFound().build());
    }
}
