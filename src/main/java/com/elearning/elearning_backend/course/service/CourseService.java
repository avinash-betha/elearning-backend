package com.elearning.elearning_backend.course.service;

import com.elearning.elearning_backend.course.dto.CourseResponse;
import com.elearning.elearning_backend.course.dto.CreateCourseRequest;
import com.elearning.elearning_backend.course.entity.CourseEntity;
import com.elearning.elearning_backend.course.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public CourseResponse create(UUID instructorId, CreateCourseRequest req) {
        CourseEntity c = new CourseEntity();
        c.setTitle(req.getTitle());
        c.setDescription(req.getDescription());
        c.setInstructorId(instructorId);
        c.setStatus("DRAFT");
        c.setCreatedAt(LocalDateTime.now());
        return map(repository.save(c));
    }

    public CourseResponse update(UUID courseId, CreateCourseRequest req) {
        CourseEntity c = repository.findById(courseId).orElseThrow();
        c.setTitle(req.getTitle());
        c.setDescription(req.getDescription());
        return map(repository.save(c));
    }

    public void archive(UUID courseId) {
        CourseEntity c = repository.findById(courseId).orElseThrow();
        c.setStatus("ARCHIVED");
        repository.save(c);
    }

    public void submit(UUID courseId) {
        CourseEntity c = repository.findById(courseId).orElseThrow();
        c.setStatus("SUBMITTED");
        repository.save(c);
    }

    public List<CourseResponse> approvedCourses() {
        return repository.findAllByStatus("APPROVED")
                .stream().map(this::map).toList();
    }

    public CourseResponse get(UUID id) {
        return map(repository.findById(id).orElseThrow());
    }

    public List<CourseResponse> submissions() {
        return repository.findAllByStatus("SUBMITTED")
                .stream().map(this::map).toList();
    }

    public void approve(UUID id) {
        CourseEntity c = repository.findById(id).orElseThrow();
        c.setStatus("APPROVED");
        repository.save(c);
    }

    public void reject(UUID id) {
        CourseEntity c = repository.findById(id).orElseThrow();
        c.setStatus("REJECTED");
        repository.save(c);
    }

    private CourseResponse map(CourseEntity c) {
        return new CourseResponse(
                c.getId(),
                c.getTitle(),
                c.getDescription(),
                c.getStatus()
        );
    }
}
