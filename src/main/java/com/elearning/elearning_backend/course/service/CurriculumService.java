package com.elearning.elearning_backend.course.service;

import com.elearning.elearning_backend.course.dto.*;
import com.elearning.elearning_backend.course.entity.CourseSectionEntity;
import com.elearning.elearning_backend.course.entity.LessonEntity;
import com.elearning.elearning_backend.course.repository.CourseSectionRepository;
import com.elearning.elearning_backend.course.repository.LessonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CurriculumService {

    private final CourseSectionRepository sectionRepo;
    private final LessonRepository lessonRepo;

    public CurriculumService(
            CourseSectionRepository sectionRepo,
            LessonRepository lessonRepo
    ) {
        this.sectionRepo = sectionRepo;
        this.lessonRepo = lessonRepo;
    }

    public List<CurriculumResponse> getCurriculum(UUID courseId) {

        return sectionRepo.findAllByCourseIdOrderByPosition(courseId)
                .stream()
                .map(section -> new CurriculumResponse(
                        section.getId(),
                        section.getTitle(),
                        section.getPosition(),
                        lessonRepo.findAllBySectionId(section.getId())
                                .stream()
                                .map(this::mapLesson)
                                .toList()
                ))
                .toList();
    }

    public void createSection(UUID courseId, CreateSectionRequest req) {
        CourseSectionEntity s = new CourseSectionEntity();
        s.setCourseId(courseId);
        s.setTitle(req.getTitle());
        s.setPosition(req.getPosition());
        sectionRepo.save(s);
    }

    public void updateSection(UUID sectionId, CreateSectionRequest req) {
        CourseSectionEntity s = sectionRepo.findById(sectionId).orElseThrow();
        s.setTitle(req.getTitle());
        s.setPosition(req.getPosition());
        sectionRepo.save(s);
    }

    public void deleteSection(UUID sectionId) {
        sectionRepo.deleteById(sectionId);
    }

    public void createLesson(UUID sectionId, CreateLessonRequest req) {
        LessonEntity l = new LessonEntity();
        l.setSectionId(sectionId);
        l.setTitle(req.getTitle());
        l.setContentType(req.getContentType());
        l.setDurationSeconds(req.getDurationSeconds());
        lessonRepo.save(l);
    }

    public void updateLesson(UUID lessonId, CreateLessonRequest req) {
        LessonEntity l = lessonRepo.findById(lessonId).orElseThrow();
        l.setTitle(req.getTitle());
        l.setContentType(req.getContentType());
        l.setDurationSeconds(req.getDurationSeconds());
        lessonRepo.save(l);
    }

    public void deleteLesson(UUID lessonId) {
        lessonRepo.deleteById(lessonId);
    }

    private LessonResponse mapLesson(LessonEntity l) {
        return new LessonResponse(
                l.getId(),
                l.getTitle(),
                l.getContentType(),
                l.getDurationSeconds()
        );
    }
}
