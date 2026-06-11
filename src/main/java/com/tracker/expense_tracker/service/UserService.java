package com.tracker.expense_tracker.service;

import com.tracker.expense_tracker.dto.request.UserRequest;
import com.tracker.expense_tracker.dto.response.UserResponse;
import com.tracker.expense_tracker.entity.User;
import com.tracker.expense_tracker.exception.DuplicateResourceException;
import com.tracker.expense_tracker.exception.ResourceNotFoundException;
import com.tracker.expense_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // CREATE user — uses DTO
    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already registered: " + request.getEmail());
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .build();

        User saved = userRepository.save(user);
        return toResponse(saved);
    }

    // GET all users
    public List<UserResponse>  getAllUsers () {
        return userRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    // GET user by id
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + id));
        return toResponse(user);
    }

    // UPDATE user
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + id));

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        // Password update — alag method banayenge later
        User updated = userRepository.save(user);
        return toResponse(updated);
    }

    // DELETE user
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + id));
        userRepository.delete(user);
    }

    // Helper: Entity → Response DTO
    private UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .build();
        // Notice: password NEVER added to response!
    }
}