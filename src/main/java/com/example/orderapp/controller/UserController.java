package com.example.orderapp.controller;

import com.example.orderapp.dto.request.PageRequest;
import com.example.orderapp.dto.request.UpdateUserRequest;
import com.example.orderapp.dto.response.SuccessResponse;
import com.example.orderapp.dto.response.UserResponse;
import com.example.orderapp.security.CustomUserDetails;
import com.example.orderapp.service.UserService;
import com.example.orderapp.util.CurrentUserProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserResponse> getCurrentUser() {
        CustomUserDetails currentUser = CurrentUserProvider.getCurrentUser();
        return ResponseEntity.ok(userService.getUserById(currentUser.getUserId()));
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Page<UserResponse>> getAllUsers(@Valid @ModelAttribute PageRequest pageRequest) {
        return ResponseEntity.ok(userService.getAllUsers(pageRequest));
    }

    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @PatchMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserResponse> updateCurrentUser(@Valid @RequestBody UpdateUserRequest request) {
        CustomUserDetails currentUser = CurrentUserProvider.getCurrentUser();
        return ResponseEntity.ok(userService.updateUser(currentUser.getUserId(), request));
    }

    @PatchMapping("/{userId}/toggle-enabled")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<SuccessResponse> toggleUserEnabled(@PathVariable UUID userId) {
        userService.toggleUserEnabled(userId);
        return ResponseEntity.ok(new SuccessResponse("Статус пользователя изменён"));
    }
}