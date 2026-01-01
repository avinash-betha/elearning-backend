package com.elearning.elearning_backend.progress.service;

import com.elearning.elearning_backend.progress.dto.LessonProgressResponse;
import com.elearning.elearning_backend.progress.dto.ProgressUpdateRequest;
import com.elearning.elearning_backend.progress.entity.LessonProgressEntity;
import com.elearning.elearning_backend.progress.repository.LessonProgressRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProgressService {

    private final LessonProgressRepository repository;

    public ProgressService(LessonProgressRepository repository) {
        this.repository = repository;
    }

    public List<LessonProgressResponse> progress(UUID userId) {
        return repository.findAllByUserId(userId)
                .stream()
                .map(p -> new LessonProgressResponse(
                        p.getLessonId(),
                        p.getWatchedSeconds(),
                        p.getCompleted()
                ))
                .toList();
    }

    public void update(
            UUID userId,
            UUID lessonId,
            ProgressUpdateRequest req
    ) {
        LessonProgressEntity p = repository
                .findByUserIdAndLessonId(userId, lessonId)
                .orElseGet(() -> {
                    LessonProgressEntity n = new LessonProgressEntity();
                    n.setUserId(userId);
                    n.setLessonId(lessonId);
                    n.setWatchedSeconds(0);
                    n.setCompleted(false);
                    return n;
                });

        p.setWatchedSeconds(req.getWatchedSeconds());
        p.setCompleted(req.getCompleted());

        repository.save(p);
    }
}
