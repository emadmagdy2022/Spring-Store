package com.spring_store.mappers;

import com.spring_store.dtos.RegisterUserRequest;
import com.spring_store.dtos.UpdateUserRequest;
import com.spring_store.dtos.UserDto;
import com.spring_store.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "createdAt",expression = "java(java.time.LocalDateTime.now())")
    UserDto toDto(User user);
    User toEntity(RegisterUserRequest request);
    void update(UpdateUserRequest request, @MappingTarget User user);
}
