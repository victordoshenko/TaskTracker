package com.example.tasktracker.mapper;

import com.example.tasktracker.dto.CreateUserDto;
import com.example.tasktracker.dto.UserDto;
import com.example.tasktracker.entity.User;
import com.example.tasktracker.enums.RoleType;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-13T14:34:39+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.2 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDto toDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserDto userDto = new UserDto();

        userDto.setId( user.getId() );
        userDto.setUsername( user.getUsername() );
        userDto.setEmail( user.getEmail() );
        Set<RoleType> set = user.getRoles();
        if ( set != null ) {
            userDto.setRoles( new LinkedHashSet<RoleType>( set ) );
        }

        return userDto;
    }

    @Override
    public User toEntity(UserDto userDto) {
        if ( userDto == null ) {
            return null;
        }

        User user = new User();

        user.setId( userDto.getId() );
        user.setUsername( userDto.getUsername() );
        user.setEmail( userDto.getEmail() );
        Set<RoleType> set = userDto.getRoles();
        if ( set != null ) {
            user.setRoles( new LinkedHashSet<RoleType>( set ) );
        }

        return user;
    }

    @Override
    public User toEntityForCreate(UserDto userDto) {
        if ( userDto == null ) {
            return null;
        }

        User user = new User();

        user.setUsername( userDto.getUsername() );
        user.setEmail( userDto.getEmail() );
        Set<RoleType> set = userDto.getRoles();
        if ( set != null ) {
            user.setRoles( new LinkedHashSet<RoleType>( set ) );
        }

        return user;
    }

    @Override
    public User toEntityFromCreateDto(CreateUserDto createUserDto) {
        if ( createUserDto == null ) {
            return null;
        }

        User user = new User();

        user.setUsername( createUserDto.getUsername() );
        user.setEmail( createUserDto.getEmail() );
        user.setPassword( createUserDto.getPassword() );
        Set<RoleType> set = createUserDto.getRoles();
        if ( set != null ) {
            user.setRoles( new LinkedHashSet<RoleType>( set ) );
        }

        return user;
    }
}
