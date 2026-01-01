package com.elearning.elearning_backend.course.controller;

import com.elearning.elearning_backend.course.dto.CurriculumResponse;
import com.elearning.elearning_backend.course.service.CurriculumService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/courses")
public class CurriculumController {

    private final CurriculumService service;

    public CurriculumController(CurriculumService service) {
        this.service = service;
    }

    @GetMapping("/{courseId}/curriculum")
    public List<CurriculumResponse> curriculum(@PathVariable UUID courseId) {
        return service.getCurriculum(courseId);
    }
}
