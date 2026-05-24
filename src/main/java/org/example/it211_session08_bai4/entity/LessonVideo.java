package org.example.it211_session08_bai4.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "lesson_videos")
@Data
public class LessonVideo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long courseId;
    private String videoUrl;
    private Boolean isFree;
}