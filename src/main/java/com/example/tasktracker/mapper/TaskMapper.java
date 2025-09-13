package com.example.tasktracker.mapper;

import com.example.tasktracker.dto.CreateTaskDto;
import com.example.tasktracker.dto.TaskDto;
import com.example.tasktracker.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Маппер для преобразования между Task и TaskDto
 */
@Mapper(componentModel = "spring")
public interface TaskMapper {

    /**
     * Преобразование Task в TaskDto
     */
    TaskDto toDto(Task task);

    /**
     * Преобразование TaskDto в Task
     */
    @Mapping(target = "author.password", ignore = true)
    @Mapping(target = "assignee.password", ignore = true)
    @Mapping(target = "observers[].password", ignore = true)
    Task toEntity(TaskDto taskDto);

    /**
     * Преобразование CreateTaskDto в Task
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "observerIds", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "assignee", ignore = true)
    @Mapping(target = "observers", ignore = true)
    Task toEntity(CreateTaskDto createTaskDto);
}
