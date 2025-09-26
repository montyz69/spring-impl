package com.example.spring1.DTO.Update;

import lombok.Data;

@Data
public class UpdateCourseRequest {
    private Long courseId;
    private String name;
    private String description;
    private String thumbnail;
}
