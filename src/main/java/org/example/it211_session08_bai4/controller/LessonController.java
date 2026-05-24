package org.example.it211_session08_bai4.controller;

import jakarta.validation.constraints.Min;
import org.example.it211_session08_bai4.service.LessonService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
@Validated
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping("/watch")
    public ResponseEntity<String> watchLesson(
            @RequestHeader("X-User") String username,
            @RequestParam @Min(value = 1, message = "ID bài giảng không hợp lệ (Phải > 0)") Long lessonId) {

        String videoUrl = lessonService.watchLesson(lessonId, username);
        return ResponseEntity.ok(videoUrl);
    }
}