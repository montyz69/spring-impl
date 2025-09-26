package com.example.spring1.DTO.Course;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetAllCourseResponse {
    private Long id;
    private String name;
    private String description;
    private String thumbnail;
    private Long createdBy;
    private List<Long> lessonIds;
    private List<Long> reviewIds;
    private List<Long> enrollmentIds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
