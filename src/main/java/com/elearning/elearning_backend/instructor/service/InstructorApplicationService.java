package com.elearning.elearning_backend.instructor.service;

import com.elearning.elearning_backend.instructor.dto.InstructorApplicationResponse;
import com.elearning.elearning_backend.instructor.entity.InstructorApplicationEntity;
import com.elearning.elearning_backend.instructor.repository.InstructorApplicationRepository;
import com.elearning.elearning_backend.user.entity.UserEntity;
import com.elearning.elearning_backend.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class InstructorApplicationService {

    private final InstructorApplicationRepository applicationRepository;
    private final UserRepository userRepository;

    public InstructorApplicationService(
            InstructorApplicationRepository applicationRepository,
            UserRepository userRepository
    ) {
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
    }

    public InstructorApplicationResponse apply(UUID userId) {

        applicationRepository.findByUserId(userId)
                .ifPresent(a -> {
                    throw new RuntimeException("Application already exists");
                });

        InstructorApplicationEntity app = new InstructorApplicationEntity();
        app.setUserId(userId);
        app.setStatus("PENDING");
        app.setAppliedAt(LocalDateTime.now());

        InstructorApplicationEntity saved = applicationRepository.save(app);

        return map(saved);
    }

    public InstructorApplicationResponse getMyApplication(UUID userId) {
        return applicationRepository.findByUserId(userId)
                .map(this::map)
                .orElse(null);
    }

    public List<InstructorApplicationResponse> getPendingApplications() {
        return applicationRepository.findAllByStatus("PENDING")
                .stream()
                .map(this::map)
                .toList();
    }

    public void approve(UUID userId) {

        InstructorApplicationEntity app =
                applicationRepository.findByUserId(userId).orElseThrow();

        app.setStatus("APPROVED");
        applicationRepository.save(app);

        UserEntity user = userRepository.findById(userId).orElseThrow();
        user.setRole("INSTRUCTOR");
        userRepository.save(user);
    }

    public void reject(UUID userId) {

        InstructorApplicationEntity app =
                applicationRepository.findByUserId(userId).orElseThrow();

        app.setStatus("REJECTED");
        applicationRepository.save(app);
    }

    private InstructorApplicationResponse map(InstructorApplicationEntity e) {
        return new InstructorApplicationResponse(
                e.getUserId(),
                e.getStatus(),
                e.getAppliedAt()
        );
    }
}
