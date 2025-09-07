package com.example.tasktracker.mapper;

import com.example.tasktracker.dto.CreateTaskDto;
import com.example.tasktracker.dto.TaskDto;
import com.example.tasktracker.dto.UserDto;
import com.example.tasktracker.entity.Task;
import com.example.tasktracker.entity.User;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-08T00:32:50+0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class TaskMapperImpl implements TaskMapper {

    @Override
    public TaskDto toDto(Task task) {
        if ( task == null ) {
            return null;
        }

        TaskDto taskDto = new TaskDto();

        taskDto.setId( task.getId() );
        taskDto.setName( task.getName() );
        taskDto.setDescription( task.getDescription() );
        taskDto.setCreatedAt( task.getCreatedAt() );
        taskDto.setUpdatedAt( task.getUpdatedAt() );
        taskDto.setStatus( task.getStatus() );
        taskDto.setAuthorId( task.getAuthorId() );
        taskDto.setAssigneeId( task.getAssigneeId() );
        Set<String> set = task.getObserverIds();
        if ( set != null ) {
            taskDto.setObserverIds( new LinkedHashSet<String>( set ) );
        }
        taskDto.setAuthor( userToUserDto( task.getAuthor() ) );
        taskDto.setAssignee( userToUserDto( task.getAssignee() ) );
        taskDto.setObservers( userSetToUserDtoSet( task.getObservers() ) );

        return taskDto;
    }

    @Override
    public Task toEntity(TaskDto taskDto) {
        if ( taskDto == null ) {
            return null;
        }

        Task task = new Task();

        task.setId( taskDto.getId() );
        task.setName( taskDto.getName() );
        task.setDescription( taskDto.getDescription() );
        task.setCreatedAt( taskDto.getCreatedAt() );
        task.setUpdatedAt( taskDto.getUpdatedAt() );
        task.setStatus( taskDto.getStatus() );
        task.setAuthorId( taskDto.getAuthorId() );
        task.setAssigneeId( taskDto.getAssigneeId() );
        Set<String> set = taskDto.getObserverIds();
        if ( set != null ) {
            task.setObserverIds( new LinkedHashSet<String>( set ) );
        }
        task.setAuthor( userDtoToUser( taskDto.getAuthor() ) );
        task.setAssignee( userDtoToUser( taskDto.getAssignee() ) );
        task.setObservers( userDtoSetToUserSet( taskDto.getObservers() ) );

        return task;
    }

    @Override
    public Task toEntity(CreateTaskDto createTaskDto) {
        if ( createTaskDto == null ) {
            return null;
        }

        Task task = new Task();

        task.setName( createTaskDto.getName() );
        task.setDescription( createTaskDto.getDescription() );
        task.setStatus( createTaskDto.getStatus() );
        task.setAuthorId( createTaskDto.getAuthorId() );
        task.setAssigneeId( createTaskDto.getAssigneeId() );

        return task;
    }

    protected UserDto userToUserDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserDto userDto = new UserDto();

        userDto.setId( user.getId() );
        userDto.setUsername( user.getUsername() );
        userDto.setEmail( user.getEmail() );

        return userDto;
    }

    protected Set<UserDto> userSetToUserDtoSet(Set<User> set) {
        if ( set == null ) {
            return null;
        }

        Set<UserDto> set1 = new LinkedHashSet<UserDto>( Math.max( (int) ( set.size() / .75f ) + 1, 16 ) );
        for ( User user : set ) {
            set1.add( userToUserDto( user ) );
        }

        return set1;
    }

    protected User userDtoToUser(UserDto userDto) {
        if ( userDto == null ) {
            return null;
        }

        User user = new User();

        user.setId( userDto.getId() );
        user.setUsername( userDto.getUsername() );
        user.setEmail( userDto.getEmail() );

        return user;
    }

    protected Set<User> userDtoSetToUserSet(Set<UserDto> set) {
        if ( set == null ) {
            return null;
        }

        Set<User> set1 = new LinkedHashSet<User>( Math.max( (int) ( set.size() / .75f ) + 1, 16 ) );
        for ( UserDto userDto : set ) {
            set1.add( userDtoToUser( userDto ) );
        }

        return set1;
    }
}
