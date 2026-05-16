package com.example.orderapp.service;

import com.example.orderapp.dto.request.PageRequest;
import com.example.orderapp.dto.request.UpdateUserRequest;
import com.example.orderapp.dto.response.UserResponse;
import com.example.orderapp.entity.User;
import com.example.orderapp.exception.BadRequestException;
import com.example.orderapp.exception.NotFoundException;
import com.example.orderapp.mapper.UserMapper;
import com.example.orderapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponse getUserById(UUID userId) {
        User user = findUserById(userId);
        return userMapper.toUserResponse(user);
    }

    public Page<UserResponse> getAllUsers(PageRequest pageRequest) {
        Pageable pageable = org.springframework.data.domain.PageRequest.of(
                pageRequest.getPageable(), pageRequest.getSize()
        );
        return userRepository.findAll(pageable).map(userMapper::toUserResponse);
    }

    @Transactional
    public UserResponse updateUser(UUID userId, UpdateUserRequest request) {
        User user = findUserById(userId);

        if (request.firstName() != null) {
            user.setFirstName(request.firstName());
        }
        if (request.lastName() != null) {
            user.setLastName(request.lastName());
        }
        if (request.email() != null) {
            if (userRepository.existsByEmail(request.email()) &&
                    !user.getEmail().equals(request.email())) {
                throw new BadRequestException("Email уже используется");
            }
            user.setEmail(request.email());
        }
        if (request.phone() != null) {
            user.setPhone(request.phone());
        }

        User updatedUser = userRepository.save(user);
        return userMapper.toUserResponse(updatedUser);
    }

    @Transactional
    public void toggleUserEnabled(UUID userId) {
        User user = findUserById(userId);
        user.setEnabled(!user.isEnabled());
        userRepository.save(user);
    }

    private User findUserById(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь не найден: " + userId));
    }
}