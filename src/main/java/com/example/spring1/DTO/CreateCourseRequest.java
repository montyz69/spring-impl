package com.example.spring1.DTO;

import lombok.Data;

@Data
public class CreateCourseRequest {
    private String name;
    private String description;
    private String thumbnail;
}

