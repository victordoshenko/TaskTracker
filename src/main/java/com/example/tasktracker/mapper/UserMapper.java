package com.example.tasktracker.mapper;

import com.example.tasktracker.dto.CreateUserDto;
import com.example.tasktracker.dto.UserDto;
import com.example.tasktracker.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Маппер для преобразования между User и UserDto
 */
@Mapper(componentModel = "spring")
public interface UserMapper {

    /**
     * Преобразование User в UserDto
     */
    UserDto toDto(User user);

    /**
     * Преобразование UserDto в User
     */
    @Mapping(target = "password", ignore = true)
    User toEntity(UserDto userDto);

    /**
     * Преобразование UserDto в User (без ID для создания)
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    User toEntityForCreate(UserDto userDto);

    /**
     * Преобразование CreateUserDto в User
     */
    @Mapping(target = "id", ignore = true)
    User toEntityFromCreateDto(CreateUserDto createUserDto);
}
