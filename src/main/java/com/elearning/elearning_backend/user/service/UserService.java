package com.elearning.elearning_backend.user.service;

import com.elearning.elearning_backend.user.dto.UpdateUserRequest;
import com.elearning.elearning_backend.user.dto.UserResponse;
import com.elearning.elearning_backend.user.entity.UserEntity;
import com.elearning.elearning_backend.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse getMe(UUID userId) {
        UserEntity user = userRepository.findById(userId).orElseThrow();
        return map(user);
    }

    public UserResponse updateMe(UUID userId, UpdateUserRequest request) {
        UserEntity user = userRepository.findById(userId).orElseThrow();
        user.setFullName(request.getFullName());
        return map(userRepository.save(user));
    }

    public UserResponse getById(UUID id) {
        return map(userRepository.findById(id).orElseThrow());
    }

    public UserResponse updateById(UUID id, UpdateUserRequest request) {
        UserEntity user = userRepository.findById(id).orElseThrow();
        user.setFullName(request.getFullName());
        return map(userRepository.save(user));
    }

    private UserResponse map(UserEntity user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole()
        );
    }
}
