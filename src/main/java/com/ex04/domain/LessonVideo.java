package com.ex04.domain;

public record LessonVideo(Long id, Long courseId, String videoUrl, Boolean isFree) {
}
