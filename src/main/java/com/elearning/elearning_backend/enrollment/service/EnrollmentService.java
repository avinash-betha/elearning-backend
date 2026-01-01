package com.elearning.elearning_backend.enrollment.service;

import com.elearning.elearning_backend.enrollment.dto.EnrollRequest;
import com.elearning.elearning_backend.enrollment.dto.EnrollmentResponse;
import com.elearning.elearning_backend.enrollment.entity.EnrollmentEntity;
import com.elearning.elearning_backend.enrollment.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repository;

    public EnrollmentService(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public void enroll(UUID userId, EnrollRequest req) {

        repository.findByUserIdAndCourseId(userId, req.getCourseId())
                .ifPresent(e -> {
                    throw new RuntimeException("Already enrolled");
                });

        EnrollmentEntity e = new EnrollmentEntity();
        e.setUserId(userId);
        e.setCourseId(req.getCourseId());
        e.setEnrolledAt(LocalDateTime.now());

        repository.save(e);
    }

    public List<EnrollmentResponse> myEnrollments(UUID userId) {
        return repository.findAllByUserId(userId)
                .stream()
                .map(e -> new EnrollmentResponse(
                        e.getCourseId(),
                        e.getEnrolledAt()
                ))
                .toList();
    }

    public List<EnrollmentResponse> courseEnrollments(UUID courseId) {
        return repository.findAllByCourseId(courseId)
                .stream()
                .map(e -> new EnrollmentResponse(
                        e.getCourseId(),
                        e.getEnrolledAt()
                ))
                .toList();
    }
}
