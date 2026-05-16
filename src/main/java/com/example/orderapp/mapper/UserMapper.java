package com.example.orderapp.mapper;

import com.example.orderapp.dto.response.UserResponse;
import com.example.orderapp.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    @Mapping(target = "fullName", source = "user", qualifiedByName = "fullName")
    @Mapping(target = "roles", source = "user", qualifiedByName = "roles")
    UserResponse toUserResponse(User user);

    @Named("fullName")
    default String getFullName(User user) {
        return user.getLastName() + " " + user.getFirstName();
    }

    @Named("roles")
    default Set<String> getRoles(User user) {
        return user.getRoles().stream()
                .map(role -> role.getName())
                .collect(Collectors.toSet());
    }
}