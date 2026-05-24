package com.ex04.service;

import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.ex04.domain.Course;
import com.ex04.domain.LessonVideo;
import com.ex04.dto.WatchLessonResponse;
import com.ex04.exception.AccessDeniedException;
import com.ex04.exception.ResourceNotFoundException;

@Service
public class LessonService {
    private final Map<Long, Course> courses = Map.of(
            1L, new Course(1L, "Spring Boot Foundation"),
            2L, new Course(2L, "REST API Masterclass")
    );

    private final Map<Long, LessonVideo> lessonVideos = Map.of(
            101L, new LessonVideo(101L, 1L, "https://cdn.example.com/videos/spring-intro.mp4", true),
            105L, new LessonVideo(105L, 1L, "https://cdn.example.com/videos/aop-error-handling.mp4", false),
            205L, new LessonVideo(205L, 2L, "https://cdn.example.com/videos/rest-security.mp4", false)
    );

    private final Map<String, Set<Long>> purchasedCoursesByUser = Map.of(
            "alice", Set.of(1L),
            "bob", Set.of(2L),
            "premium", Set.of(1L, 2L)
    );

    public WatchLessonResponse watchLesson(String username, Long lessonId) {
        LessonVideo lessonVideo = lessonVideos.get(lessonId);

        if (lessonVideo == null || !courses.containsKey(lessonVideo.courseId())) {
            throw new ResourceNotFoundException("Lesson video was not found.");
        }

        if (!Boolean.TRUE.equals(lessonVideo.isFree()) && !hasPurchasedCourse(username, lessonVideo.courseId())) {
            throw new AccessDeniedException("You have not purchased this course yet.");
        }

        return new WatchLessonResponse(lessonVideo.id(), lessonVideo.courseId(), lessonVideo.videoUrl());
    }

    private boolean hasPurchasedCourse(String username, Long courseId) {
        String normalizedUsername = username == null ? "" : username.trim().toLowerCase();
        return purchasedCoursesByUser.getOrDefault(normalizedUsername, Set.of()).contains(courseId);
    }
}
