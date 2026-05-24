package org.example.it211_session08_bai4.service;

import org.example.it211_session08_bai4.entity.LessonVideo;
import org.example.it211_session08_bai4.exception.CourseAccessDeniedException;
import org.example.it211_session08_bai4.exception.ResourceNotFoundException;
import org.example.it211_session08_bai4.repository.LessonVideoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class LessonService {

    private final LessonVideoRepository lessonVideoRepository;

    public LessonService(LessonVideoRepository lessonVideoRepository) {
        this.lessonVideoRepository = lessonVideoRepository;
    }

    public String watchLesson(Long lessonId, String username) {
        LessonVideo video = lessonVideoRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Video bài giảng không tồn tại hoặc đã bị xóa."));

        if (!video.getIsFree()) {
            boolean hasPurchased = checkUserPurchase(username, video.getCourseId());
            if (!hasPurchased) {
                throw new CourseAccessDeniedException("You have not purchased this course yet.");
            }
        }

        return video.getVideoUrl();
    }

    private boolean checkUserPurchase(String username, Long courseId) {
        return "VIP_USER".equals(username);
    }
}